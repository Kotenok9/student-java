package edu.course.lab04;

import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class BookTest {
    @Test void equalIsbnFindsValueInHashMap() {
        Book first = new Book("978-1", "First title");
        Book second = new Book("978-1", "Another title");
        Map<Book, String> shelf = new HashMap<>();
        shelf.put(first, "stored");
        assertEquals("stored", shelf.get(second));
        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test void differentIsbnMeansDifferentBooks() {
        assertNotEquals(new Book("978-1", "Book"), new Book("978-2", "Book"));
    }
}