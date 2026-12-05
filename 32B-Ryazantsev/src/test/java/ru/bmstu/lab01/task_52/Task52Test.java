package ru.bmstu.lab01.task_52;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

import org.junit.jupiter.api.Test;

/** Проверяет минимумы столбцов матрицы. */
class Task52Test {
    @Test
    void shouldFindMinimumsInDifferentRowsOfPositiveMatrix() {
        int[][] matrix = {{2, 8, 7}, {5, 3, 6}, {4, 4, 1}, {9, 4, 5}};

        assertArrayEquals(new int[] {2, 3, 1}, Task52.solve(matrix));
    }

    @Test
    void shouldFindMinimumOfSingleColumnAtIntBoundary() {
        int[][] matrix = {{Integer.MAX_VALUE}, {0}, {-7}, {Integer.MIN_VALUE}};

        assertArrayEquals(new int[] {Integer.MIN_VALUE}, Task52.solve(matrix));
    }

    @Test
    void shouldReturnSeparateMinimumsForSingleRow() {
        int[][] matrix = {{Integer.MIN_VALUE, 0, Integer.MAX_VALUE}};

        assertArrayEquals(new int[] {Integer.MIN_VALUE, 0, Integer.MAX_VALUE}, Task52.solve(matrix));
    }

    @Test
    void shouldHandleEqualValuesInEachColumn() {
        assertArrayEquals(new int[] {5, 0}, Task52.solve(new int[][] {{5, 0}, {5, 0}, {5, 0}}));
    }

    @Test
    void shouldLeaveInputUnchangedAndReturnSeparateArray() {
        int[][] matrix = {{5, -1}, {3, 4}};

        int[] actual = Task52.solve(matrix);

        assertArrayEquals(new int[] {3, -1}, actual);
        assertArrayEquals(new int[][] {{5, -1}, {3, 4}}, matrix);
        assertNotSame(matrix[0], actual);
        assertNotSame(matrix[1], actual);
    }
}
