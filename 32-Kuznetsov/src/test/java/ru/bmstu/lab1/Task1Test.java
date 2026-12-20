package ru.bmstu.lab1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Task1Test {
    @Test
    void shouldHandleMixed() {
        assertEquals("1 9" + "\n", ConsoleTestSupport.run("5 3 1 7 2 9", Task1::main));
    }

    @Test
    void shouldHandleEqual() {
        assertEquals("5 5" + "\n", ConsoleTestSupport.run("2 5 5", Task1::main));
    }

    @Test
    void shouldHandleDescending() {
        assertEquals("-10 -2" + "\n", ConsoleTestSupport.run("3 -2 -5 -10", Task1::main));
    }

    @Test
    void shouldHandleIncreasing() {
        assertEquals("1 3" + "\n", ConsoleTestSupport.run("3 1 2 3", Task1::main));
    }

    @Test
    void shouldHandleMinimumLength() {
        assertEquals("-3 -1\n", ConsoleTestSupport.run("2 -3 -1", Task1::main));
    }

    @Test
    void shouldHandleMaximumLength() {
        String input = "99999" + " 1".repeat(99_999);
        String expected = "1 1\n";
        assertEquals(expected, ConsoleTestSupport.run(input, Task1::main));
    }
}
