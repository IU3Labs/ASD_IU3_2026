package ru.bmstu.lab1.task_2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.bmstu.lab1.ConsoleTestSupport.runTask;

import org.junit.jupiter.api.Test;

/**
 * Проверки решения задачи 2.
 */
class Task2Test {

    @Test
    void shouldReturnIndexOfElementWhenElementExists() {
        String input = "5\n10 20 30 40 50\n30\n";
        String actual = runTask(input, () -> Task2.main(new String[0])).trim();

        assertEquals("2", actual);
    }

    @Test
    void shouldReturnMinusOneWhenElementDoesNotExist() {
        String input = "3\n1 2 3\n5\n";
        String actual = runTask(input, () -> Task2.main(new String[0])).trim();

        assertEquals("-1", actual);
    }
}
