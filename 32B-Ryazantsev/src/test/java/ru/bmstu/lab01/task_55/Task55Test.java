package ru.bmstu.lab01.task_55;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Проверяет сумму побочной диагонали. */
class Task55Test {
    @Test
    void shouldSumOnlySecondaryDiagonal() {
        int[][] matrix = {
            {100, 2, 3, -4},
            {5, 200, 0, 8},
            {9, 17, 300, 12},
            {-3, 14, 15, 400}
        };

        assertEquals(10L, Task55.solve(matrix));
    }

    @Test
    void shouldReturnTheOnlyElementForSingleCell() {
        assertEquals(-8L, Task55.solve(new int[][] {{-8}}));
    }

    @Test
    void shouldIgnoreLargeValuesOutsideSecondaryDiagonal() {
        int[][] matrix = {{Integer.MAX_VALUE, 0}, {0, Integer.MAX_VALUE}};

        assertEquals(0L, Task55.solve(matrix));
    }

    @Test
    void shouldKeepSecondaryDiagonalSumBelowIntRange() {
        int[][] matrix = {{1, Integer.MIN_VALUE}, {Integer.MIN_VALUE, 2}};

        assertEquals(-4_294_967_296L, Task55.solve(matrix));
    }
}
