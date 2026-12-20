package ru.bmstu.lab1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Task8Test {
    @Test
    void shouldHandleMixed() {
        assertEquals("2 4\n-1 -3" + "\n", ConsoleTestSupport.run("5 -1 2 0 -3 4", Task8::main));
    }

    @Test
    void shouldHandlePositive() {
        assertEquals("1 2 3\n" + "\n", ConsoleTestSupport.run("3 1 2 3", Task8::main));
    }

    @Test
    void shouldHandleNegative() {
        assertEquals("\n-1 -2 -3" + "\n", ConsoleTestSupport.run("3 -1 -2 -3", Task8::main));
    }

    @Test
    void shouldHandleZeros() {
        assertEquals("\n" + "\n", ConsoleTestSupport.run("2 0 0", Task8::main));
    }

    @Test
    void shouldHandleMinimumLength() {
        assertEquals("\n-3 -1\n", ConsoleTestSupport.run("2 -3 -1", Task8::main));
    }

    @Test
    void shouldHandleMaximumLength() {
        String input = "99999" + " 1".repeat(99_999);
        String expected = "1 ".repeat(99_998) + "1\n\n";
        assertEquals(expected, ConsoleTestSupport.run(input, Task8::main));
    }
}
