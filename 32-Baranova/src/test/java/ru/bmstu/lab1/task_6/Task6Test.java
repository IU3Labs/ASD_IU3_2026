package ru.bmstu.lab1.task_6;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.bmstu.lab1.ConsoleTestSupport.runTask;

import org.junit.jupiter.api.Test;

/**
 * Проверки решения задачи 6.
 */
class Task6Test {

    @Test
    void shouldReturnCountOfElementsGreaterThanAverage() {
        String input = "4\n1 2 3 10\n";
        String actual = runTask(input, () -> Task6.main(new String[0])).trim();

        assertEquals("1", actual);
    }

    @Test
    void shouldReturnZeroWhenNoElementGreaterThanAverage() {
        String input = "3\n5 5 5\n";
        String actual = runTask(input, () -> Task6.main(new String[0])).trim();

        assertEquals("0", actual);
    }
}
