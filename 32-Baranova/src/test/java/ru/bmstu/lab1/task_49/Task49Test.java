package ru.bmstu.lab1.task_49;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.bmstu.lab1.ConsoleTestSupport.runTask;

import org.junit.jupiter.api.Test;

/**
 * Проверки решения задачи 49.
 */
class Task49Test {

    @Test
    void shouldReturnRowSumsWhenMatrixIsGiven() {
        String input = "2 3\n1 2 3\n4 5 6\n";
        String actual = runTask(input, () -> Task49.main(new String[0])).trim();

        assertEquals("6 15", actual);
    }

    @Test
    void shouldHandleNegativeNumbersInMatrix() {
        String input = "2 2\n-1 2\n3 -4\n";
        String actual = runTask(input, () -> Task49.main(new String[0])).trim();

        assertEquals("1 -1", actual);
    }
}
