package edu.course.lab01;

/** Набор простых методов для работы с числами и строками. */
public final class CourseToolkit {
    private CourseToolkit() {
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    /** Проверяет, является ли число простым. */
    public static boolean isPrime(int number) {
        if (number < 2) return false;
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) return false;
        }
        return true;
    }

    /** Проверяет палиндром точно, учитывая регистр и пробелы. */
    public static boolean isPalindrome(String text) {
        if (text == null) throw new IllegalArgumentException("text must not be null");
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    /** Вычисляет среднее арифметическое без изменения массива. */
    public static double average(int[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("values must not be null or empty");
        }
        long sum = 0;
        for (int value : values) sum += value;
        return (double) sum / values.length;
    }
}