package edu.course.lab06;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class SampleAnalyticsTest {

    private final SampleAnalytics analytics = new SampleAnalytics();

    private List<DataSample> samples() {
        return new ArrayList<>(List.of(
                new DataSample("s-03", "cat", "camera", 8, SampleStatus.READY),
                new DataSample("s-02", "dog", "scanner", 3, SampleStatus.NEW),
                new DataSample("s-01", "bird", "camera", 3, SampleStatus.READY),
                new DataSample("s-04", "fish", "sensor", 12, SampleStatus.PROCESSED)
        ));
    }

    @Test
    void countsObservationsByStatus() {
        Map<SampleStatus, Integer> counts = analytics.countByStatus(samples());

        assertEquals(2, counts.size());
        assertEquals(2, counts.get(SampleStatus.READY));
        assertEquals(1, counts.get(SampleStatus.NEW));
        assertEquals(1, counts.get(SampleStatus.PROCESSED));
    }

    @Test
    void returnsUniqueSources() {
        Set<String> sources = analytics.uniqueSources(samples());

        assertEquals(Set.of("camera", "scanner", "sensor"), sources);
    }

    @Test
    void sortsByFeatureCountAndThenIdWithoutChangingInput() {
        List<DataSample> original = samples();
        List<String> originalOrder = original.stream().map(DataSample::getId).toList();

        List<DataSample> sorted = analytics.sortedByFeatureCount(original);

        assertEquals(List.of("s-01", "s-02", "s-03", "s-04"),
                sorted.stream().map(DataSample::getId).toList());
        assertEquals(originalOrder, original.stream().map(DataSample::getId).toList());
        assertNotSame(original, sorted);
    }

    @Test
    void rejectsNullSample() {
        List<DataSample> invalid = new ArrayList<>();
        invalid.add(null);

        assertThrows(IllegalArgumentException.class, () -> analytics.countByStatus(invalid));
        assertThrows(IllegalArgumentException.class, () -> analytics.uniqueSources(invalid));
        assertThrows(IllegalArgumentException.class, () -> analytics.sortedByFeatureCount(invalid));
    }
}
