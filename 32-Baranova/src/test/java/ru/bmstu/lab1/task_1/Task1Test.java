package ru.bmstu.lab1.task_1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.bmstu.lab1.ConsoleTestSupport.runTask;

import org.junit.jupiter.api.Test;

/**
 * Проверки решения задачи 1.
 */
class Task1Test {

    @Test
    void shouldReturnMinAndMaxWhenArrayIsGiven() {
        String input = "4\n10 3 20 5\n";
        String actual = runTask(input, () -> Task1.main(new String[0])).trim();

        assertEquals("3 20", actual);
    }

    @Test
    void shouldHandleIdenticalElements() {
        String input = "3\n7 7 7\n";
        String actual = runTask(input, () -> Task1.main(new String[0])).trim();

        assertEquals("7 7", actual);
    }
}
