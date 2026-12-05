package ru.bmstu.lab01.task_51;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

/** Проверяет максимумы строк матрицы. */
class Task51Test {
    @Test
    void shouldFindMaximumsAtDifferentPositions() {
        int[][] matrix = {
            {-4, -9, -8, -6, -5},
            {-11, -7, -3, -9, -8},
            {-6, -6, -6, -6, -6},
            {-9, -4, -1, -5, 0}
        };

        assertArrayEquals(new int[] {-4, -3, -6, 0}, Task51.solve(matrix));
    }

    @Test
    void shouldCompareValuesAtIntBoundaries() {
        int[][] matrix = {
            {Integer.MIN_VALUE, Integer.MAX_VALUE},
            {Integer.MIN_VALUE, Integer.MIN_VALUE}
        };

        assertArrayEquals(new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE}, Task51.solve(matrix));
    }

    @Test
    void shouldFindMaximumOfSingleRow() {
        assertArrayEquals(new int[] {-2}, Task51.solve(new int[][] {{-8, -2, -5}}));
    }

    @Test
    void shouldReturnMaximumForEachRowOfSingleColumn() {
        assertArrayEquals(new int[] {5, -1, 0}, Task51.solve(new int[][] {{5}, {-1}, {0}}));
    }
}
