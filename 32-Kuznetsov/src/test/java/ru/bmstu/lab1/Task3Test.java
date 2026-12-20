package ru.bmstu.lab1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Task3Test {
    @Test
    void shouldHandleSeveral() {
        assertEquals("2" + "\n", ConsoleTestSupport.run("4 1 2 1 3 1", Task3::main));
    }

    @Test
    void shouldHandleNone() {
        assertEquals("0" + "\n", ConsoleTestSupport.run("3 1 2 3 5", Task3::main));
    }

    @Test
    void shouldHandleAll() {
        assertEquals("3" + "\n", ConsoleTestSupport.run("3 1 1 1 1", Task3::main));
    }

    @Test
    void shouldHandleMinimumLength() {
        assertEquals("1\n", ConsoleTestSupport.run("2 -3 -1 -3", Task3::main));
    }

    @Test
    void shouldHandleMaximumLength() {
        String input = "99999" + " 1".repeat(99_999) + " 2";
        String expected = "0\n";
        assertEquals(expected, ConsoleTestSupport.run(input, Task3::main));
    }
}
