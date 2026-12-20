package ru.bmstu.lab1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Task5Test {
    @Test
    void shouldHandleOdd() {
        assertEquals("9" + "\n", ConsoleTestSupport.run("5 1 2 3 4 5", Task5::main));
    }

    @Test
    void shouldHandleEven() {
        assertEquals("4" + "\n", ConsoleTestSupport.run("4 1 2 3 4", Task5::main));
    }

    @Test
    void shouldHandleOverflow() {
        assertEquals("4294967294" + "\n", ConsoleTestSupport.run("3 2147483647 0 2147483647", Task5::main));
    }

    @Test
    void shouldHandleMinimumLength() {
        assertEquals("-3\n", ConsoleTestSupport.run("2 -3 -1", Task5::main));
    }

    @Test
    void shouldHandleMaximumLength() {
        String input = "99999" + " 1".repeat(99_999);
        String expected = "50000\n";
        assertEquals(expected, ConsoleTestSupport.run(input, Task5::main));
    }
}
