package ru.bmstu.lab01.task_49;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

/** Проверяет суммы строк матрицы. */
class Task49Test {
    @Test
    void shouldSumRowsIndependently() {
        int[][] matrix = {{1, 2, 0}, {-4, 5, -6}, {0, 0, 0}};

        assertArrayEquals(new long[] {3, -5, 0}, Task49.solve(matrix));
    }

    @Test
    void shouldSumAllElementsOfSingleRow() {
        assertArrayEquals(new long[] {-5}, Task49.solve(new int[][] {{7, -5, 0, -7}}));
    }

    @Test
    void shouldReturnOneSumPerRowForSingleColumn() {
        assertArrayEquals(new long[] {5, -2, 0}, Task49.solve(new int[][] {{5}, {-2}, {0}}));
    }

    @Test
    void shouldKeepSumsOutsideIntRange() {
        int[][] matrix = {
            {Integer.MAX_VALUE, Integer.MAX_VALUE},
            {Integer.MIN_VALUE, Integer.MIN_VALUE}
        };

        assertArrayEquals(new long[] {4_294_967_294L, -4_294_967_296L}, Task49.solve(matrix));
    }

    @Test
    void shouldSumEveryRowOfLargeRectangularMatrix() {
        int rows = 200;
        int columns = 499;
        int[][] matrix = new int[rows][columns];
        long[] expected = new long[rows];

        for (int row = 0; row < rows; row++) {
            Arrays.fill(matrix[row], 7);
            matrix[row][0] = row;
            matrix[row][columns - 1] = -2 * row;
            expected[row] = (columns - 2L) * 7 - row;
        }

        assertArrayEquals(expected, Task49.solve(matrix));
    }
}
