package ru.bmstu.lab1.task_31;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.bmstu.lab1.ConsoleTestSupport.runTask;

import org.junit.jupiter.api.Test;

/**
 * Проверки решения задачи 31.
 */
class Task31Test {

    @Test
    void shouldReturnScalarProductWhenArraysAreGiven() {
        String input = "3\n1 2 3\n4 5 6\n";
        String actual = runTask(input, () -> Task31.main(new String[0])).trim();

        assertEquals("32", actual);
    }

    @Test
    void shouldReturnZeroWhenOrthogonalArrays() {
        String input = "2\n1 0\n0 1\n";
        String actual = runTask(input, () -> Task31.main(new String[0])).trim();

        assertEquals("0", actual);
    }

    @Test
    void shouldHandleLargeNumbersWithoutOverflow() {
        String input = "3\n2147483647 2147483647 2147483647\n"
                + "2147483647 2147483647 2147483647\n";
        String actual = runTask(input, () -> Task31.main(new String[0])).trim();

        assertEquals("13835058042397261827", actual);
    }
}
