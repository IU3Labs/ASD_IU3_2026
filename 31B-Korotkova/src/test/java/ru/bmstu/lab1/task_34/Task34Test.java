package ru.bmstu.lab1.task_34;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Task34Test {
    @Test void shouldFindMixedSubarray() {
        assertEquals(6L, Task34.maxSum(new int[]{-2, 1, -3, 4, -1, 2, 1, -5}));
    }
    @Test void shouldFindLargestNegative() { assertEquals(-2L, Task34.maxSum(new int[]{-5, -2})); }
    @Test void shouldAvoidIntOverflow() {
        assertEquals(4294967294L, Task34.maxSum(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}));
    }
}
