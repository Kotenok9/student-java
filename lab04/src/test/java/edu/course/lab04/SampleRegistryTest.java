package edu.course.lab04;

import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class SampleRegistryTest {
    private DataSample sample(String id, String label) {
        return new DataSample(id, label, new double[]{1.0, 2.0});
    }

    @Test void equalKeyInstancesFindTheSameValue() {
        SampleRegistry registry = new SampleRegistry();
        registry.put(new SampleId("animals", 7), sample("s7", "cat"));
        assertEquals("cat", registry.get(new SampleId("animals", 7)).getLabel());
    }

    @Test void equalKeyReplacesValueWithoutGrowingRegistry() {
        SampleRegistry registry = new SampleRegistry();
        registry.put(new SampleId("animals", 7), sample("s7", "cat"));
        registry.put(new SampleId("animals", 7), sample("s7", "dog"));
        assertEquals(1, registry.size());
        assertEquals("dog", registry.get(new SampleId("animals", 7)).getLabel());
    }

    @Test void unequalKeysWithSameHashKeepSeparateValues() {
        SampleId first = new SampleId("animals", 7);
        SampleId second = new SampleId("plants", 7);
        assertNotEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        SampleRegistry registry = new SampleRegistry();
        registry.put(first, sample("a", "cat"));
        registry.put(second, sample("b", "oak"));
        assertEquals(2, registry.size());
        assertEquals("cat", registry.get(first).getLabel());
        assertEquals("oak", registry.get(second).getLabel());
    }

    @Test void equalsHandlesNullAndOtherTypes() {
        SampleId id = new SampleId("animals", 1);
        assertNotEquals(null, id);
        assertFalse(id.equals("animals:1"));
    }

    @Test void supportsContainsRemoveAndSize() {
        SampleRegistry registry = new SampleRegistry();
        SampleId id = new SampleId("animals", 1);
        registry.put(id, sample("a", "cat"));
        assertTrue(registry.contains(id));
        assertNotNull(registry.remove(id));
        assertFalse(registry.contains(id));
        assertEquals(0, registry.size());
    }

    @Test void changingMutableKeyCanBreakHashMapLookup() {
        class MutableKey {
            private int number;
            MutableKey(int number) { this.number = number; }
            @Override public int hashCode() { return number; }
            @Override public boolean equals(Object other) {
                return other instanceof MutableKey key && number == key.number;
            }
        }
        MutableKey key = new MutableKey(1);
        Map<MutableKey, String> map = new HashMap<>();
        map.put(key, "value");
        key.number = 2;
        assertNull(map.get(key));
    }
}