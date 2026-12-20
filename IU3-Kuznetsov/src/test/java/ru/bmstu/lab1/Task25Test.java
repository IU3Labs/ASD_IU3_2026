package ru.bmstu.lab1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Task25Test {
    @Test
    void shouldHandlePositive() {
        assertEquals("6" + "\n", ConsoleTestSupport.run("3 1 2 3", Task25::main));
    }

    @Test
    void shouldHandleNegative() {
        assertEquals("-6" + "\n", ConsoleTestSupport.run("3 -1 -2 -3", Task25::main));
    }

    @Test
    void shouldHandleLarge() {
        assertEquals("4294967294" + "\n", ConsoleTestSupport.run("2 2147483647 2147483647", Task25::main));
    }

    @Test
    void shouldHandleMinimumLength() {
        assertEquals("-4\n", ConsoleTestSupport.run("2 -3 -1", Task25::main));
    }

    @Test
    void shouldHandleMaximumLength() {
        String input = "99999" + " 1".repeat(99_999);
        String expected = "99999\n";
        assertEquals(expected, ConsoleTestSupport.run(input, Task25::main));
    }
}
