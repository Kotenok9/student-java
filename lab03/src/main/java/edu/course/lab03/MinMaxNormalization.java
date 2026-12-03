package edu.course.lab03;

/** Масштабирует значения в диапазон от 0 до 1. */
public final class MinMaxNormalization implements NormalizationStrategy {
    @Override
    public double[] normalize(double[] values) {
        validate(values);
        double min = values[0];
        double max = values[0];
        for (double value : values) {
            min = Math.min(min, value);
            max = Math.max(max, value);
        }
        double[] result = new double[values.length];
        double range = max - min;
        if (range == 0.0) return result;
        for (int i = 0; i < values.length; i++) {
            result[i] = (values[i] - min) / range;
        }
        return result;
    }

    static void validate(double[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("values must not be null or empty");
        }
        for (double value : values) {
            if (!Double.isFinite(value)) throw new IllegalArgumentException("values must be finite");
        }
    }
}