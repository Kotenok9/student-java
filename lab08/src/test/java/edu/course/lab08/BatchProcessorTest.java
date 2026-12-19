package edu.course.lab08;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import static org.junit.jupiter.api.Assertions.*;

class BatchProcessorTest {
    private final BatchProcessor<Integer, Integer> processor = new BatchProcessor<>();

    @Test
    void processesSequentiallyInInputOrder() {
        List<Integer> input = new ArrayList<>(List.of(1, 2, 3));
        List<TaskResult<Integer>> results =
                processor.processSequentially(input, value -> value * 10);
        assertEquals(List.of(0, 1, 2), results.stream().map(TaskResult::index).toList());
        assertEquals(List.of(10, 20, 30), results.stream().map(TaskResult::value).toList());
        assertTrue(results.stream().allMatch(TaskResult::isSuccess));
        assertEquals(List.of(1, 2, 3), input);
    }

    @Test
    void keepsSuccessfulSequentialResultsWhenOneTaskFails() {
        List<TaskResult<Integer>> results = processor.processSequentially(
                List.of(1, 2, 3), value -> {
                    if (value == 2) throw new IllegalArgumentException("bad input");
                    return value * 10;
                });
        assertTrue(results.get(0).isSuccess());
        assertFalse(results.get(1).isSuccess());
        assertInstanceOf(IllegalArgumentException.class, results.get(1).error());
        assertTrue(results.get(2).isSuccess());
    }

    @Test
    void concurrentResultsKeepInputOrderEvenWhenCompletionOrderDiffers()
            throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        CountDownLatch secondFinished = new CountDownLatch(1);
        try {
            List<TaskResult<Integer>> results = processor.processConcurrently(
                    List.of(1, 2), value -> {
                        if (value == 1) secondFinished.await();
                        else secondFinished.countDown();
                        return value * 10;
                    }, executor);
            assertEquals(List.of(0, 1), results.stream().map(TaskResult::index).toList());
            assertEquals(List.of(10, 20), results.stream().map(TaskResult::value).toList());
        } finally {
            executor.shutdown();
        }
    }

    @Test
    void keepsSuccessfulConcurrentResultsWhenOneTaskFails() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        try {
            List<TaskResult<Integer>> results = processor.processConcurrently(
                    List.of(1, 2, 3), value -> {
                        if (value == 2) throw new IllegalStateException("bad part");
                        return value * 10;
                    }, executor);
            assertTrue(results.get(0).isSuccess());
            assertFalse(results.get(1).isSuccess());
            assertInstanceOf(IllegalStateException.class, results.get(1).error());
            assertTrue(results.get(2).isSuccess());
        } finally {
            executor.shutdown();
        }
    }

    @Test
    void handlesEmptyInput() throws Exception {
        assertTrue(processor.processSequentially(List.of(), value -> value).isEmpty());
        ExecutorService executor = Executors.newFixedThreadPool(1);
        try {
            assertTrue(processor.processConcurrently(List.of(), value -> value, executor).isEmpty());
        } finally {
            executor.shutdown();
        }
    }

    @Test
    void rejectsNullArguments() {
        assertThrows(NullPointerException.class,
                () -> processor.processSequentially(null, value -> value));
        assertThrows(NullPointerException.class,
                () -> processor.processSequentially(List.of(), null));
    }
}
