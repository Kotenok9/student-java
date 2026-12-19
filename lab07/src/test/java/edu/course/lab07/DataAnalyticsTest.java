package edu.course.lab07;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class DataAnalyticsTest {
    private final DataAnalytics analytics = new DataAnalytics();
    private DataSample s(String id, String label, int count, SampleStatus status) {
        return new DataSample(id, label, "camera", count, status);
    }

    @Test void filtersByStatusAndHandlesEmptyList() {
        List<DataSample> data = List.of(s("a","Cat",8,SampleStatus.READY),
                s("b","Dog",4,SampleStatus.NEW));
        assertEquals(List.of("a"), analytics.filterByStatus(data, SampleStatus.READY)
                .stream().map(DataSample::getId).toList());
        assertTrue(analytics.filterByStatus(List.of(), SampleStatus.NEW).isEmpty());
    }

    @Test void normalizesAndSortsLabels() {
        assertEquals(List.of("cat","cat","dog"), analytics.sortedNormalizedLabels(List.of(
                s("a"," Dog ",8,SampleStatus.READY), s("b","cat",4,SampleStatus.NEW),
                s("c","CAT ",6,SampleStatus.PROCESSED))));
    }

    @Test void groupsLabelsWithGroupingByAndCounting() {
        assertEquals(Map.of("cat",2L,"dog",1L), analytics.countByLabel(List.of(
                s("a","Cat",8,SampleStatus.READY), s("b"," cat ",4,SampleStatus.NEW),
                s("c","Dog",6,SampleStatus.PROCESSED))));
    }

    @Test void returnsUniqueSourcesInFirstAppearanceOrder() {
        assertEquals(List.of("camera", "sensor"), List.copyOf(analytics.uniqueSources(List.of(
                new DataSample("a", "Cat", "Camera", 8, SampleStatus.READY),
                new DataSample("b", "Dog", "sensor", 4, SampleStatus.NEW),
                new DataSample("c", "Bird", "camera", 6, SampleStatus.PROCESSED)))));
    }

    @Test void findsMaximumAndReturnsEmptyOptional() {
        assertEquals("b", analytics.findMaxFeatureCount(List.of(
                s("a","Cat",8,SampleStatus.READY), s("b","Dog",12,SampleStatus.NEW)))
                .orElseThrow().getId());
        assertTrue(analytics.findMaxFeatureCount(List.of()).isEmpty());
    }

    @Test void sortsByTwoKeysWithoutChangingInput() {
        List<DataSample> data = new ArrayList<>(List.of(
                s("b","Cat",4,SampleStatus.READY), s("a","Dog",4,SampleStatus.NEW),
                s("c","Bird",9,SampleStatus.PROCESSED)));
        List<DataSample> original = new ArrayList<>(data);
        assertEquals(List.of("a","b","c"), analytics.sortedByFeatureCountThenId(data)
                .stream().map(DataSample::getId).toList());
        assertEquals(original, data);
    }

    @Test void rejectsNullArguments() {
        assertThrows(NullPointerException.class,
                () -> analytics.filterByStatus(null, SampleStatus.NEW));
        assertThrows(NullPointerException.class,
                () -> analytics.filterByStatus(List.of(), null));
    }
}
