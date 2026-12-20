package ru.bmstu.lab1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Task49Test {
    @Test
    void shouldHandleSquare() {
        assertEquals("3 7" + "\n", ConsoleTestSupport.run("2 2 1 2 3 4", Task49::main));
    }

    @Test
    void shouldHandleRow() {
        assertEquals("3" + "\n", ConsoleTestSupport.run("1 2 1 2", Task49::main));
    }

    @Test
    void shouldHandleColumn() {
        assertEquals("1 2 3" + "\n", ConsoleTestSupport.run("3 1 1 2 3", Task49::main));
    }

    @Test
    void shouldHandleOverflow() {
        assertEquals("4294967294" + "\n", ConsoleTestSupport.run("1 2 2147483647 2147483647", Task49::main));
    }

    @Test
    void shouldHandleSingleCell() {
        assertEquals("-7\n", ConsoleTestSupport.run("1 1 -7", Task49::main));
    }

    @Test
    void shouldHandleRectangularMatrix() {
        assertEquals("6 4\n", ConsoleTestSupport.run("2 3 1 2 3 -1 0 5", Task49::main));
    }

    @Test
    void shouldHandleLargeMatrix() {
        String input = "300 400" + " 2".repeat(300 * 400);
        String expected = "800 ".repeat(299) + "800\n";
        assertEquals(expected, ConsoleTestSupport.run(input, Task49::main));
    }
}
