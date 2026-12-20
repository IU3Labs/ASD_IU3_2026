package ru.bmstu.lab1.task_9;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.bmstu.lab1.ConsoleTestSupport.runTask;

import org.junit.jupiter.api.Test;

/**
 * Проверки решения задачи 9.
 */
class Task9Test {

    @Test
    void shouldReturnYesWhenArrayIsSorted() {
        String input = "4\n1 2 2 5\n";
        String actual = runTask(input, () -> Task9.main(new String[0])).trim();

        assertEquals("YES", actual);
    }

    @Test
    void shouldReturnNoWhenArrayIsNotSorted() {
        String input = "4\n1 3 2 5\n";
        String actual = runTask(input, () -> Task9.main(new String[0])).trim();

        assertEquals("NO", actual);
    }
}
