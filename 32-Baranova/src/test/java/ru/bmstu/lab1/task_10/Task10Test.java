package ru.bmstu.lab1.task_10;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.bmstu.lab1.ConsoleTestSupport.runTask;

import org.junit.jupiter.api.Test;

/**
 * Проверки решения задачи 10.
 */
class Task10Test {

    @Test
    void shouldReturnLastIndexWhenMultipleMultiplesExist() {
        String input = "4\n10 15 20 7\n5\n";
        String actual = runTask(input, () -> Task10.main(new String[0])).trim();

        assertEquals("2", actual);
    }

    @Test
    void shouldReturnMinusOneWhenNoMultipleExists() {
        String input = "3\n1 2 3\n5\n";
        String actual = runTask(input, () -> Task10.main(new String[0])).trim();

        assertEquals("-1", actual);
    }
}
