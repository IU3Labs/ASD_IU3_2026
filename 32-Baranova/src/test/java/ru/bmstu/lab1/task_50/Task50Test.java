package ru.bmstu.lab1.task_50;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.bmstu.lab1.ConsoleTestSupport.runTask;

import org.junit.jupiter.api.Test;

/**
 * Проверки решения задачи 50.
 */
class Task50Test {

    @Test
    void shouldReturnColumnSumsWhenMatrixIsGiven() {
        String input = "2 3\n1 2 3\n4 5 6\n";
        String actual = runTask(input, () -> Task50.main(new String[0])).trim();

        assertEquals("5 7 9", actual);
    }

    @Test
    void shouldHandleNegativeNumbersInMatrixColumns() {
        String input = "2 2\n1 -2\n-3 4\n";
        String actual = runTask(input, () -> Task50.main(new String[0])).trim();

        assertEquals("-2 2", actual);
    }
}
