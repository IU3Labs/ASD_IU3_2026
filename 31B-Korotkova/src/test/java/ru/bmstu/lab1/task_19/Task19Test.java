package ru.bmstu.lab1.task_19;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class Task19Test {
    @Test void shouldMergeDuplicates() {
        assertArrayEquals(new int[]{-2, 1, 1, 3, 5}, Task19.merge(new int[]{1, 3}, new int[]{-2, 1, 5}));
    }
    @Test void shouldMergeEmptyRight() {
        assertArrayEquals(new int[]{2}, Task19.merge(new int[]{2}, new int[]{}));
    }
    @Test void shouldMergeEmptyLeft() {
        assertArrayEquals(new int[]{2}, Task19.merge(new int[]{}, new int[]{2}));
    }
}
