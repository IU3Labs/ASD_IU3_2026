package ru.bmstu.lab1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.Random;

import org.junit.jupiter.api.Test;

class Task28Test {
    @Test
    void shouldHandleOdd() {
        assertEquals("2" + "\n", ConsoleTestSupport.run("3 3 1 2", Task28::main));
    }

    @Test
    void shouldHandleEven() {
        assertEquals("2.5" + "\n", ConsoleTestSupport.run("4 1 2 3 4", Task28::main));
    }

    @Test
    void shouldHandleEqual() {
        assertEquals("7.0" + "\n", ConsoleTestSupport.run("4 7 7 7 7", Task28::main));
    }

    @Test
    void shouldHandleOverflow() {
        assertEquals("2.147483647E9" + "\n", ConsoleTestSupport.run("2 2147483647 2147483647", Task28::main));
    }

    @Test
    void shouldHandleNegative() {
        assertEquals("-2.147483648E9" + "\n", ConsoleTestSupport.run("2 -2147483648 -2147483648", Task28::main));
    }

    @Test
    void shouldHandleMinimumLength() {
        assertEquals("-2.0\n", ConsoleTestSupport.run("2 -3 -1", Task28::main));
    }

    @Test
    void shouldMatchSortedReferenceAtMaximumLength() {
        int[] values = new Random(28L).ints(99_999).toArray();
        StringBuilder input = new StringBuilder(Integer.toString(values.length));
        for (int value : values) {
            input.append(' ').append(value);
        }
        Arrays.sort(values);
        String expected = values[values.length / 2] + "\n";
        assertEquals(expected, ConsoleTestSupport.run(input.toString(), Task28::main));
    }

    @Test
    void shouldHandleRepeatedMiddleValues() {
        assertEquals("4.0\n", ConsoleTestSupport.run("6 9 -1 4 4 0 7", Task28::main));
    }

    @Test
    void shouldHandleDescendingInput() {
        assertEquals("3\n", ConsoleTestSupport.run("5 5 4 3 2 1", Task28::main));
    }
}
