package ru.bmstu.lab1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Task7Test {
    @Test
    void shouldHandleMaximumFirst() {
        assertEquals("8" + "\n", ConsoleTestSupport.run("3 9 8 7", Task7::main));
    }

    @Test
    void shouldHandleMaximumLast() {
        assertEquals("2" + "\n", ConsoleTestSupport.run("3 1 2 3", Task7::main));
    }

    @Test
    void shouldHandleMixed() {
        assertEquals("5" + "\n", ConsoleTestSupport.run("4 5 1 9 2", Task7::main));
    }

    @Test
    void shouldHandleMinimumBoundary() {
        assertEquals("-2147483648" + "\n", ConsoleTestSupport.run("2 -2147483648 -2147483647", Task7::main));
    }
}
