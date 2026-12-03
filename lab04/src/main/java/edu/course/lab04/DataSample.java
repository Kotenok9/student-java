package edu.course.lab04;

/** Минимальная неизменяемая модель значения для SampleRegistry. */
public final class DataSample {
    private final String id;
    private final String label;
    private final double[] features;

    public DataSample(String id, String label, double[] features) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id must not be blank");
        if (label == null || label.isBlank()) throw new IllegalArgumentException("label must not be blank");
        if (features == null) throw new IllegalArgumentException("features must not be null");
        this.id = id;
        this.label = label;
        this.features = features.clone();
    }

    public String getId() { return id; }
    public String getLabel() { return label; }
    public double[] getFeatures() { return features.clone(); }
}