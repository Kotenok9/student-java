package edu.course.lab07;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/** Подготовительное упражнение на filter, map и sorted. */
public final class StreamExercises {
    private StreamExercises() { }

    public static List<String> normalizedSortedWords(List<String> words) {
        Objects.requireNonNull(words, "words");
        return words.stream().filter(Objects::nonNull)
                .filter(word -> !word.isBlank())
                .map(String::trim)
                .map(word -> word.toUpperCase(Locale.ROOT))
                .sorted(Comparator.comparingInt(String::length)
                        .thenComparing(Comparator.naturalOrder()))
                .toList();
    }
}
