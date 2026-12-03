package edu.course.lab03;

/** Вычитает среднее значение вектора из каждого элемента. */
public final class MeanCenteringNormalization implements NormalizationStrategy {
    @Override
    public double[] normalize(double[] values) {
        MinMaxNormalization.validate(values);
        double sum = 0.0;
        for (double value : values) sum += value;
        double mean = sum / values.length;
        double[] result = new double[values.length];
        for (int i = 0; i < values.length; i++) result[i] = values[i] - mean;
        return result;
    }
}