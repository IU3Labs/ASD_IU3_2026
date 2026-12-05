package ru.bmstu.lab1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class task_12_test {

    @Test
    void shouldFindPair() {
        assertArrayEquals(new int[]{0, 3},
                task_12.findPair(new int[]{1, 2, 3, 4, 5}, 5));
    }

    @Test
    void shouldReturnMinusOneWhenNoPair() {
        assertArrayEquals(new int[]{-1, -1},
                task_12.findPair(new int[]{1, 2, 3}, 100));
    }

    @Test
    void shouldHandleDuplicates() {
        assertArrayEquals(new int[]{0, 1},
                task_12.findPair(new int[]{2, 2, 2}, 4));
    }

    @Test
    void shouldHandleEmptyArray() {
        assertArrayEquals(new int[]{-1, -1},
                task_12.findPair(new int[]{}, 0));
    }

    @Test
    void shouldHandleSingleElement() {
        assertArrayEquals(new int[]{-1, -1},
                task_12.findPair(new int[]{5}, 10));
    }

    @Test
    void shouldHandleNegativeNumbers() {
        assertArrayEquals(new int[]{0, 2},
                task_12.findPair(new int[]{-3, 1, 4}, 1));
    }

    @Test
    void shouldChooseMinimumSecondIndex() {
        assertArrayEquals(new int[]{0, 1},
                task_12.findPair(new int[]{1, 4, 4}, 5));
    }

    @Test
    void shouldAvoidIntegerOverflow() {
        assertArrayEquals(new int[]{-1, -1},
                task_12.findPair(
                        new int[]{Integer.MAX_VALUE, 1},
                        Integer.MIN_VALUE));
    }
}
