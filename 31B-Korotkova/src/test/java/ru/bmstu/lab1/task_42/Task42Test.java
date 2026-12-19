package ru.bmstu.lab1.task_42;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class Task42Test {
    @Test void shouldInsertBetweenDuplicates() {
        assertArrayEquals(new int[]{1, 3, 3, 5}, Task42.insert(new int[]{1, 3, 5}, 3));
    }
    @Test void shouldInsertFirst() { assertArrayEquals(new int[]{0, 1}, Task42.insert(new int[]{1}, 0)); }
    @Test void shouldInsertLast() { assertArrayEquals(new int[]{1, 3}, Task42.insert(new int[]{1}, 3)); }
}
