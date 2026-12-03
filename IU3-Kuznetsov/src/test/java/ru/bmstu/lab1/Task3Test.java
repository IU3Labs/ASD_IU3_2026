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
}
