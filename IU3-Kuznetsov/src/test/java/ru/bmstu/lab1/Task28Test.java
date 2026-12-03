package ru.bmstu.lab1;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
}
