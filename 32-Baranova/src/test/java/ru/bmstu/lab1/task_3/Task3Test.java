package ru.bmstu.lab1.task_3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.bmstu.lab1.ConsoleTestSupport.runTask;

import org.junit.jupiter.api.Test;

/**
 * Проверки решения задачи 3.
 */
class Task3Test {

    @Test
    void shouldReturnCountWhenElementAppearsMultipleTimes() {
        String input = "5\n10 20 10 40 10\n10\n";
        String actual = runTask(input, () -> Task3.main(new String[0])).trim();

        assertEquals("3", actual);
    }

    @Test
    void shouldReturnZeroWhenElementDoesNotExist() {
        String input = "3\n1 2 3\n5\n";
        String actual = runTask(input, () -> Task3.main(new String[0])).trim();

        assertEquals("0", actual);
    }
}
