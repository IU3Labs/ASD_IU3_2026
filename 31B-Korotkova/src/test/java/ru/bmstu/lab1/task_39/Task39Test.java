package ru.bmstu.lab1.task_39;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class Task39Test {
    @Test void shouldRotateBeyondLength() {
        int[] a = {1, 2, 3, 4};
        Task39.rotate(a, 6);
        assertArrayEquals(new int[]{3, 4, 1, 2}, a);
    }
    @Test void shouldPreserveFullRotation() {
        int[] a = {1, 2};
        Task39.rotate(a, 2);
        assertArrayEquals(new int[]{1, 2}, a);
    }
    @Test void shouldHandleEmpty() { Task39.rotate(new int[]{}, 3); }
}
