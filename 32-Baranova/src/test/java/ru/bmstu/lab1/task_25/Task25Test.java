package ru.bmstu.lab1.task_25;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.bmstu.lab1.ConsoleTestSupport.runTask;

import org.junit.jupiter.api.Test;

/**
 * Проверки решения задачи 25.
 */
class Task25Test {

    @Test
    void shouldReturnSumWhenPositiveArrayIsGiven() {
        String input = "4\n5 10 15 20\n";
        String actual = runTask(input, () -> Task25.main(new String[0])).trim();

        assertEquals("50", actual);
    }

    @Test
    void shouldReturnSumWhenNegativeAndPositiveArrayIsGiven() {
        String input = "3\n-5 10 -3\n";
        String actual = runTask(input, () -> Task25.main(new String[0])).trim();

        assertEquals("2", actual);
    }
}
