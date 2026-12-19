package edu.course.lab07;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

class StreamExercisesTest {
    @Test
    void transformsWordsAndDoesNotChangeSource() {
        List<String> words = new ArrayList<>(List.of("java", "", "git", "maven", "api"));
        List<String> original = new ArrayList<>(words);
        assertEquals(List.of("API", "GIT", "JAVA", "MAVEN"),
                StreamExercises.normalizedSortedWords(words));
        assertEquals(original, words);
    }
}
