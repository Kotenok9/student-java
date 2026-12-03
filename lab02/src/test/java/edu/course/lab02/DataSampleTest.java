package edu.course.lab02;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DataSampleTest {
    @Test
    void createsSampleAndCalculatesAverage() {
        DataSample sample = new DataSample("s1", "cat", SampleStatus.READY, new double[]{2, 4, 6});
        assertEquals(4.0, sample.averageFeatures(), 1e-9);
        assertTrue(sample.isReady());
    }

    @Test
    void changesStatus() {
        DataSample sample = new DataSample("s1", "cat", SampleStatus.NEW, new double[]{1});
        sample.changeStatus(SampleStatus.READY);
        assertTrue(sample.isReady());
    }

    @Test
    void copiesArrayOnInputAndOutput() {
        double[] input = {1, 2};
        DataSample sample = new DataSample("s1", "cat", SampleStatus.NEW, input);
        input[0] = 99;
        double[] returned = sample.getFeatures();
        returned[1] = 88;
        assertArrayEquals(new double[]{1, 2}, sample.getFeatures());
    }

    @Test
    void rejectsInvalidRequiredFields() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("", "cat", SampleStatus.NEW, new double[]{1}));
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("s", " ", SampleStatus.NEW, new double[]{1}));
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("s", "cat", null, new double[]{1}));
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("s", "cat", SampleStatus.NEW, null));
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("s", "cat", SampleStatus.NEW, new double[]{}));
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("s", "cat", SampleStatus.NEW, new double[]{Double.NaN}));
    }

    @Test
    void rejectsNullStatusChange() {
        DataSample sample = new DataSample("s", "cat", SampleStatus.NEW, new double[]{1});
        assertThrows(IllegalArgumentException.class, () -> sample.changeStatus(null));
    }
}