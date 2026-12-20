package ru.bmstu.lab1.task_26;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.bmstu.lab1.ConsoleTestSupport.runTask;

import org.junit.jupiter.api.Test;

/**
 * Проверки решения задачи 26.
 */
class Task26Test {

    @Test
    void shouldReturnProductWhenArrayIsGiven() {
        String input = "3\n2 3 4\n";
        String actual = runTask(input, () -> Task26.main(new String[0])).trim();

        assertEquals("24", actual);
    }

    @Test
    void shouldHandleZeroInArray() {
        String input = "3\n5 0 10\n";
        String actual = runTask(input, () -> Task26.main(new String[0])).trim();

        assertEquals("0", actual);
    }

    @Test
    void shouldHandleNegativeNumbers() {
        String input = "3\n-2 3 4\n";
        String actual = runTask(input, () -> Task26.main(new String[0])).trim();

        assertEquals("999999983", actual);
    }
}
