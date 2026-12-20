package ru.bmstu.lab1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Task2Test {
    @Test
    void shouldHandleFirst() {
        assertEquals("0" + "\n", ConsoleTestSupport.run("4 4 8 4 16 4", Task2::main));
    }

    @Test
    void shouldHandleMiddle() {
        assertEquals("2" + "\n", ConsoleTestSupport.run("4 4 8 15 16 15", Task2::main));
    }

    @Test
    void shouldHandleAbsent() {
        assertEquals("-1" + "\n", ConsoleTestSupport.run("3 1 2 3 5", Task2::main));
    }

    @Test
    void shouldHandleLast() {
        assertEquals("1" + "\n", ConsoleTestSupport.run("2 1 2 2", Task2::main));
    }

    @Test
    void shouldHandleMinimumLength() {
        assertEquals("1\n", ConsoleTestSupport.run("2 -3 -1 -1", Task2::main));
    }

    @Test
    void shouldHandleMaximumLength() {
        String input = "99999" + " 1".repeat(99_999) + " 2";
        String expected = "-1\n";
        assertEquals(expected, ConsoleTestSupport.run(input, Task2::main));
    }
}
