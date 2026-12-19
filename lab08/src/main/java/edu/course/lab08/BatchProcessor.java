package edu.course.lab08;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/** Обрабатывает набор элементов последовательно или с помощью executor. */
public final class BatchProcessor<T, R> {

    public List<TaskResult<R>> processSequentially(
            List<T> inputs, TaskFunction<T, R> function) {
        Objects.requireNonNull(inputs, "inputs");
        Objects.requireNonNull(function, "function");

        List<TaskResult<R>> results = new ArrayList<>(inputs.size());
        for (int index = 0; index < inputs.size(); index++) {
            try {
                results.add(TaskResult.success(index, function.apply(inputs.get(index))));
            } catch (Exception exception) {
                results.add(TaskResult.failure(index, exception));
            }
        }
        return List.copyOf(results);
    }

    public List<TaskResult<R>> processConcurrently(
            List<T> inputs, TaskFunction<T, R> function,
            ExecutorService executor) throws InterruptedException {
        Objects.requireNonNull(inputs, "inputs");
        Objects.requireNonNull(function, "function");
        Objects.requireNonNull(executor, "executor");

        List<Future<TaskResult<R>>> futures = new ArrayList<>(inputs.size());
        try {
            for (int index = 0; index < inputs.size(); index++) {
                final int taskIndex = index;
                final T input = inputs.get(index);
                Callable<TaskResult<R>> task = () -> {
                    try {
                        return TaskResult.success(taskIndex, function.apply(input));
                    } catch (Exception exception) {
                        return TaskResult.failure(taskIndex, exception);
                    }
                };
                futures.add(executor.submit(task));
            }

            List<TaskResult<R>> results = new ArrayList<>(futures.size());
            // Получаем Future в порядке отправки, поэтому порядок результата совпадает с входом.
            for (Future<TaskResult<R>> future : futures) {
                try {
                    results.add(future.get());
                } catch (ExecutionException exception) {
                    Throwable cause = exception.getCause();
                    Exception error = cause instanceof Exception
                            ? (Exception) cause
                            : new RuntimeException("Task failed unexpectedly", cause);
                    results.add(TaskResult.failure(results.size(), error));
                }
            }
            return List.copyOf(results);
        } catch (InterruptedException exception) {
            futures.forEach(future -> future.cancel(true));
            Thread.currentThread().interrupt();
            throw exception;
        }
    }
}
