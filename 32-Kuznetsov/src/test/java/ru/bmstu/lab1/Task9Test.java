package ru.bmstu.lab1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Task9Test {
    @Test
    void shouldHandleSorted() {
        assertEquals("YES" + "\n", ConsoleTestSupport.run("3 1 2 3", Task9::main));
    }

    @Test
    void shouldHandleUnsorted() {
        assertEquals("NO" + "\n", ConsoleTestSupport.run("3 3 2 1", Task9::main));
    }

    @Test
    void shouldHandleEqual() {
        assertEquals("YES" + "\n", ConsoleTestSupport.run("3 1 1 1", Task9::main));
    }

    @Test
    void shouldHandleLateFailure() {
        assertEquals("NO" + "\n", ConsoleTestSupport.run("4 1 2 3 0", Task9::main));
    }

    @Test
    void shouldHandleMinimumLength() {
        assertEquals("YES\n", ConsoleTestSupport.run("2 -3 -3", Task9::main));
    }

    @Test
    void shouldHandleMaximumLength() {
        String input = "99999" + " 1".repeat(99_999);
        String expected = "YES\n";
        assertEquals(expected, ConsoleTestSupport.run(input, Task9::main));
    }
}
