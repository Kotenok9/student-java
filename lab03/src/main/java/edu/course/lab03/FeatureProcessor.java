package edu.course.lab03;

/** Обрабатывает признаки с помощью внедренной стратегии. */
public final class FeatureProcessor {
    private final NormalizationStrategy strategy;

    public FeatureProcessor(NormalizationStrategy strategy) {
        if (strategy == null) throw new IllegalArgumentException("strategy must not be null");
        this.strategy = strategy;
    }

    public double[] process(double[] values) {
        return strategy.normalize(values);
    }
}