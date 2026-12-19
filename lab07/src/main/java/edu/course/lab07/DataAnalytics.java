package edu.course.lab07;

import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

/** Аналитические операции над наблюдениями с использованием Stream API. */
public final class DataAnalytics {
    public List<DataSample> filterByStatus(List<DataSample> samples, SampleStatus status) {
        Objects.requireNonNull(samples, "samples");
        Objects.requireNonNull(status, "status");
        return samples.stream().filter(Objects::nonNull)
                .filter(sample -> sample.getStatus() == status).toList();
    }

    public List<String> sortedNormalizedLabels(List<DataSample> samples) {
        Objects.requireNonNull(samples, "samples");
        return samples.stream().filter(Objects::nonNull)
                .map(DataSample::getLabel)
                .map(label -> label.trim().toLowerCase(Locale.ROOT))
                .sorted().toList();
    }

    public Map<String, Long> countByLabel(List<DataSample> samples) {
        Objects.requireNonNull(samples, "samples");
        return samples.stream().filter(Objects::nonNull)
                .map(DataSample::getLabel)
                .map(label -> label.trim().toLowerCase(Locale.ROOT))
                .collect(Collectors.groupingBy(label -> label, TreeMap::new,
                        Collectors.counting()));
    }

    /** Возвращает уникальные нормализованные источники в порядке первого появления. */
    public Set<String> uniqueSources(List<DataSample> samples) {
        Objects.requireNonNull(samples, "samples");
        return samples.stream().filter(Objects::nonNull)
                .map(DataSample::getSource)
                .map(source -> source.trim().toLowerCase(Locale.ROOT))
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    public Optional<DataSample> findMaxFeatureCount(List<DataSample> samples) {
        Objects.requireNonNull(samples, "samples");
        return samples.stream().filter(Objects::nonNull)
                .max(Comparator.comparingInt(DataSample::getFeatureCount));
    }

    public List<DataSample> sortedByFeatureCountThenId(List<DataSample> samples) {
        Objects.requireNonNull(samples, "samples");
        return samples.stream().filter(Objects::nonNull)
                .sorted(Comparator.comparingInt(DataSample::getFeatureCount)
                        .thenComparing(DataSample::getId)).toList();
    }
}
