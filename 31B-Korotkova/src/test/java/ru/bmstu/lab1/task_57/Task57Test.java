package ru.bmstu.lab1.task_57;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class Task57Test {
    @Test void shouldTraverseRectangle() {
        assertArrayEquals(new int[]{1, 2, 3, 6, 9, 8, 7, 4, 5},
            Task57.spiral(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}));
    }
    @Test void shouldTraverseOneColumn() {
        assertArrayEquals(new int[]{1, 2, 3}, Task57.spiral(new int[][]{{1}, {2}, {3}}));
    }
    @Test void shouldTraverseOneRow() {
        assertArrayEquals(new int[]{1, 2, 3}, Task57.spiral(new int[][]{{1, 2, 3}}));
    }
    @Test void shouldHandleEmptyMatrix() {
        assertArrayEquals(new int[]{}, Task57.spiral(new int[][]{}));
    }
}
