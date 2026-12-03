package ru.bmstu.lab1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Task1Test {
    @Test
    void shouldHandleMixed() {
        assertEquals("1 9" + "\n", ConsoleTestSupport.run("5 3 1 7 2 9", Task1::main));
    }

    @Test
    void shouldHandleEqual() {
        assertEquals("5 5" + "\n", ConsoleTestSupport.run("2 5 5", Task1::main));
    }

    @Test
    void shouldHandleDescending() {
        assertEquals("-10 -2" + "\n", ConsoleTestSupport.run("3 -2 -5 -10", Task1::main));
    }

    @Test
    void shouldHandleIncreasing() {
        assertEquals("1 3" + "\n", ConsoleTestSupport.run("3 1 2 3", Task1::main));
    }
}
