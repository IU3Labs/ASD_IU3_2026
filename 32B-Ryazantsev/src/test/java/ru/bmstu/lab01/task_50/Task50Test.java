package ru.bmstu.lab01.task_50;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

/** Проверяет суммы столбцов матрицы. */
class Task50Test {
    @Test
    void shouldSumColumnsOfTallMatrix() {
        int[][] matrix = {{5, -4}, {7, 2}, {0, 3}, {-10, 2}};

        assertArrayEquals(new long[] {2, 3}, Task50.solve(matrix));
    }

    @Test
    void shouldReturnSeparateSumsForSingleRow() {
        assertArrayEquals(new long[] {7, -8, 0, 9}, Task50.solve(new int[][] {{7, -8, 0, 9}}));
    }

    @Test
    void shouldSumAllElementsOfSingleColumn() {
        assertArrayEquals(new long[] {-1}, Task50.solve(new int[][] {{1}, {2}, {-4}}));
    }

    @Test
    void shouldKeepSumsOutsideIntRange() {
        int[][] matrix = {
            {Integer.MAX_VALUE, Integer.MIN_VALUE},
            {Integer.MAX_VALUE, Integer.MIN_VALUE}
        };

        assertArrayEquals(new long[] {4_294_967_294L, -4_294_967_296L}, Task50.solve(matrix));
    }

    @Test
    void shouldSumEveryColumnOfLargeRectangularMatrix() {
        int rows = 499;
        int columns = 200;
        int[][] matrix = new int[rows][columns];
        long[] expected = new long[columns];

        for (int column = 0; column < columns; column++) {
            int value = column - columns / 2;
            for (int[] row : matrix) {
                row[column] = value;
            }
            expected[column] = (long) value * rows;
        }

        assertArrayEquals(expected, Task50.solve(matrix));
    }
}
