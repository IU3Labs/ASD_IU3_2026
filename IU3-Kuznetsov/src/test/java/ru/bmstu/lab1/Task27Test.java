package ru.bmstu.lab1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Task27Test {
    @Test
    void shouldHandleRegular() {
        assertEquals("13" + "\n", ConsoleTestSupport.run("2 2 3", Task27::main));
    }

    @Test
    void shouldHandleNegative() {
        assertEquals("13" + "\n", ConsoleTestSupport.run("2 -2 3", Task27::main));
    }

    @Test
    void shouldHandleBeyondLong() {
        assertEquals("13835058055282163712\n",
                ConsoleTestSupport.run("3 -2147483648 -2147483648 -2147483648", Task27::main));
    }

    @Test
    void shouldHandleMinimumLength() {
        assertEquals("10\n", ConsoleTestSupport.run("2 -3 -1", Task27::main));
    }

    @Test
    void shouldHandleMaximumLength() {
        String input = "99999" + " 1".repeat(99_999);
        String expected = "99999\n";
        assertEquals(expected, ConsoleTestSupport.run(input, Task27::main));
    }
}
