package ru.bmstu.lab1.task_7;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.bmstu.lab1.ConsoleTestSupport.runTask;

import org.junit.jupiter.api.Test;

/**
 * Проверки решения задачи 7.
 */
class Task7Test {

    @Test
    void shouldReturnSecondMaxWhenArrayIsGiven() {
        String input = "4\n10 5 20 15\n";
        String actual = runTask(input, () -> Task7.main(new String[0])).trim();

        assertEquals("15", actual);
    }

    @Test
    void shouldReturnSecondMaxWithNegativeNumbers() {
        String input = "3\n-10 -5 -20\n";
        String actual = runTask(input, () -> Task7.main(new String[0])).trim();

        assertEquals("-10", actual);
    }
}
