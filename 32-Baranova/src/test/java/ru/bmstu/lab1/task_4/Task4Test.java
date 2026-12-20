package ru.bmstu.lab1.task_4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.bmstu.lab1.ConsoleTestSupport.runTask;

import org.junit.jupiter.api.Test;

/**
 * Проверки решения задачи 4.
 */
class Task4Test {

    @Test
    void shouldReturnAllIndicesWhenElementAppearsMultipleTimes() {
        String input = "5\n10 20 10 40 10\n10\n";
        String actual = runTask(input, () -> Task4.main(new String[0]));

        assertEquals("0 2 4\n", actual);
    }

    @Test
    void shouldReturnEmptyWhenElementDoesNotExist() {
        String input = "3\n1 2 3\n5\n";
        String actual = runTask(input, () -> Task4.main(new String[0]));

        assertEquals("\n", actual);
    }
}
