package ru.bmstu.lab1.task_27;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.bmstu.lab1.ConsoleTestSupport.runTask;

import org.junit.jupiter.api.Test;

/**
 * Проверки решения задачи 27.
 */
class Task27Test {

    @Test
    void shouldReturnSumOfSquaresWhenArrayIsGiven() {
        String input = "3\n1 2 3\n";
        String actual = runTask(input, () -> Task27.main(new String[0])).trim();

        assertEquals("14", actual);
    }

    @Test
    void shouldHandleNegativeNumbersInSquares() {
        String input = "2\n-3 4\n";
        String actual = runTask(input, () -> Task27.main(new String[0])).trim();

        assertEquals("25", actual);
    }

    @Test
    void shouldHandleLargeNumbersWithoutOverflow() {
        String input = "3\n2147483647 2147483647 2147483647\n";
        String actual = runTask(input, () -> Task27.main(new String[0])).trim();

        assertEquals("13835058042397261827", actual);
    }
}
