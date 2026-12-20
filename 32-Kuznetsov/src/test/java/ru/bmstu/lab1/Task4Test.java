package ru.bmstu.lab1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Task4Test {
    @Test
    void shouldHandleSeveral() {
        assertEquals("0 2" + "\n", ConsoleTestSupport.run("3 1 2 1 1", Task4::main));
    }

    @Test
    void shouldHandleAll() {
        assertEquals("0 1 2" + "\n", ConsoleTestSupport.run("3 1 1 1 1", Task4::main));
    }

    @Test
    void shouldHandleNone() {
        assertEquals("" + "\n", ConsoleTestSupport.run("3 1 2 3 5", Task4::main));
    }

    @Test
    void shouldHandleMinimumLength() {
        assertEquals("0\n", ConsoleTestSupport.run("2 -3 -1 -3", Task4::main));
    }

    @Test
    void shouldHandleMaximumLength() {
        String input = "99999" + " 1".repeat(99_999) + " 2";
        String expected = "\n";
        assertEquals(expected, ConsoleTestSupport.run(input, Task4::main));
    }
}
