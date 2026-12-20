package ru.bmstu.lab1.task_11;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.bmstu.lab1.ConsoleTestSupport.runTask;

import org.junit.jupiter.api.Test;

/**
 * Проверки решения задачи 11.
 */
class Task11Test {

    @Test
    void shouldReturnClosestToAverageElement() {
        String input = "3\n1 2 10\n";
        String actual = runTask(input, () -> Task11.main(new String[0])).trim();

        assertEquals("2", actual);
    }

    @Test
    void shouldReturnFirstWhenEquidistant() {
        String input = "2\n1 3\n";
        String actual = runTask(input, () -> Task11.main(new String[0])).trim();

        assertEquals("1", actual);
    }
}
