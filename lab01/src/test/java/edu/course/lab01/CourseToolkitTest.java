package edu.course.lab01;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CourseToolkitTest {
    @Test void returnsTrueForEvenNumber() { assertTrue(CourseToolkit.isEven(8)); }
    @Test void returnsFalseForOddNumber() { assertFalse(CourseToolkit.isEven(7)); }
    @Test void returnsTrueForNegativeEvenNumber() { assertTrue(CourseToolkit.isEven(-8)); }
    @Test void returnsTrueForZero() { assertTrue(CourseToolkit.isEven(0)); }

    @Test void recognizesPrimeNumbers() {
        assertTrue(CourseToolkit.isPrime(2));
        assertTrue(CourseToolkit.isPrime(3));
        assertTrue(CourseToolkit.isPrime(47));
    }

    @Test void rejectsNumbersBelowTwoAndCompositeNumbers() {
        assertFalse(CourseToolkit.isPrime(-5));
        assertFalse(CourseToolkit.isPrime(0));
        assertFalse(CourseToolkit.isPrime(1));
        assertFalse(CourseToolkit.isPrime(49));
        assertFalse(CourseToolkit.isPrime(100));
    }

    @Test void recognizesPalindromes() {
        assertTrue(CourseToolkit.isPalindrome(""));
        assertTrue(CourseToolkit.isPalindrome("a"));
        assertTrue(CourseToolkit.isPalindrome("level"));
        assertTrue(CourseToolkit.isPalindrome("топот"));
    }

    @Test void comparesPalindromeExactly() {
        assertFalse(CourseToolkit.isPalindrome("Level"));
        assertFalse(CourseToolkit.isPalindrome("two words"));
        assertFalse(CourseToolkit.isPalindrome("hello"));
    }

    @Test void rejectsNullText() {
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.isPalindrome(null));
    }

    @Test void calculatesAverageWithFractionalResult() {
        assertEquals(2.5, CourseToolkit.average(new int[]{1, 2, 3, 4}), 1e-9);
    }

    @Test void calculatesAverageForNegativeValues() {
        assertEquals(-3.0, CourseToolkit.average(new int[]{-2, -4}), 1e-9);
    }

    @Test void doesNotChangeInputArray() {
        int[] values = {1, 2, 3};
        CourseToolkit.average(values);
        assertArrayEquals(new int[]{1, 2, 3}, values);
    }

    @Test void rejectsNullAndEmptyArrays() {
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.average(null));
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.average(new int[]{}));
    }
}