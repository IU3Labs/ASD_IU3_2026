package ru.bmstu.lab1.task_9;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Task9Test {
    @Test void shouldAcceptDuplicates() { assertTrue(Task9.sorted(new int[]{-2, 0, 0, 4})); }
    @Test void shouldRejectInversion() { assertFalse(Task9.sorted(new int[]{1, 3, 2})); }
    @Test void shouldAcceptSingle() { assertTrue(Task9.sorted(new int[]{4})); }
}
