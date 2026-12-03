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
}
