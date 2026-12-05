package ru.bmstu.lab01.task_54;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Проверяет сумму главной диагонали. */
class Task54Test {
    @Test
    void shouldSumOnlyMainDiagonal() {
        int[][] matrix = {
            {3, 70, -8, 14},
            {-2, -4, 200, 6},
            {11, 12, 0, -30},
            {9, 80, 2, 9}
        };

        assertEquals(8L, Task54.solve(matrix));
    }

    @Test
    void shouldReturnTheOnlyElementForSingleCell() {
        assertEquals(-8L, Task54.solve(new int[][] {{-8}}));
    }

    @Test
    void shouldKeepMainDiagonalSumAboveIntRange() {
        int[][] matrix = {{Integer.MAX_VALUE, 0}, {0, Integer.MAX_VALUE}};

        assertEquals(4_294_967_294L, Task54.solve(matrix));
    }
}
