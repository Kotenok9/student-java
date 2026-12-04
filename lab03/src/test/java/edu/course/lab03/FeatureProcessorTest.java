package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FeatureProcessorTest {
    @Test void minMaxScalesValuesToZeroAndOne() {
        assertArrayEquals(new double[]{0, 0.5, 1},
                new FeatureProcessor(new MinMaxNormalization()).process(new double[]{2, 4, 6}), 1e-9);
    }
    @Test void minMaxHandlesConstantVector() {
        assertArrayEquals(new double[]{0, 0},
                new FeatureProcessor(new MinMaxNormalization()).process(new double[]{5, 5}), 1e-9);
    }
    @Test void meanCenteringSubtractsMean() {
        assertArrayEquals(new double[]{-2, 0, 2},
                new FeatureProcessor(new MeanCenteringNormalization()).process(new double[]{1, 3, 5}), 1e-9);
    }
    @Test void strategiesDoNotModifyInput() {
        double[] input = {1, 2, 3};
        new FeatureProcessor(new MeanCenteringNormalization()).process(input);
        assertArrayEquals(new double[]{1, 2, 3}, input, 1e-9);
    }
    @Test void rejectsInvalidInput() {
        FeatureProcessor processor = new FeatureProcessor(new MinMaxNormalization());
        assertThrows(IllegalArgumentException.class, () -> processor.process(null));
        assertThrows(IllegalArgumentException.class, () -> processor.process(new double[]{}));
        assertThrows(IllegalArgumentException.class,
                () -> processor.process(new double[]{1, Double.POSITIVE_INFINITY}));
    }
}