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
}
