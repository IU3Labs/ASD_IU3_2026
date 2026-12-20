package ru.bmstu.lab1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Task10Test {
    @Test
    void shouldHandleLast() {
        assertEquals("3" + "\n", ConsoleTestSupport.run("4 2 4 5 6 2", Task10::main));
    }

    @Test
    void shouldHandleNone() {
        assertEquals("-1" + "\n", ConsoleTestSupport.run("3 1 3 5 2", Task10::main));
    }

    @Test
    void shouldHandleNegativeDivisor() {
        assertEquals("1" + "\n", ConsoleTestSupport.run("4 -4 0 3 5 -2", Task10::main));
    }

    @Test
    void shouldHandleMinimumLength() {
        assertEquals("-1\n", ConsoleTestSupport.run("2 -3 -1 2", Task10::main));
    }

    @Test
    void shouldHandleMaximumLength() {
        String input = "99999" + " 1".repeat(99_999) + " 2";
        String expected = "-1\n";
        assertEquals(expected, ConsoleTestSupport.run(input, Task10::main));
    }
}
