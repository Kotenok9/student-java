package edu.course.lab04;

import java.util.HashMap;
import java.util.Map;

/** Реестр наблюдений, использующий неизменяемый SampleId как ключ. */
public final class SampleRegistry {
    private final Map<SampleId, DataSample> samples = new HashMap<>();

    public void put(SampleId id, DataSample sample) {
        if (id == null || sample == null) throw new IllegalArgumentException("id and sample are required");
        samples.put(id, sample);
    }

    public DataSample get(SampleId id) {
        if (id == null) throw new IllegalArgumentException("id must not be null");
        return samples.get(id);
    }

    public DataSample remove(SampleId id) {
        if (id == null) throw new IllegalArgumentException("id must not be null");
        return samples.remove(id);
    }

    public boolean contains(SampleId id) {
        if (id == null) throw new IllegalArgumentException("id must not be null");
        return samples.containsKey(id);
    }

    public int size() {
        return samples.size();
    }
}