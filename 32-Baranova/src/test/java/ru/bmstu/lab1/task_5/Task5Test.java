package ru.bmstu.lab1.task_5;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.bmstu.lab1.ConsoleTestSupport.runTask;

import org.junit.jupiter.api.Test;

/**
 * Проверки решения задачи 5.
 */
class Task5Test {

    @Test
    void shouldReturnSumOfEvenIndicesWhenArrayIsGiven() {
        String input = "4\n10 20 30 40\n";
        String actual = runTask(input, () -> Task5.main(new String[0])).trim();

        assertEquals("40", actual);
    }

    @Test
    void shouldReturnSumForOddLengthArray() {
        String input = "5\n5 10 15 20 25\n";
        String actual = runTask(input, () -> Task5.main(new String[0])).trim();

        assertEquals("45", actual);
    }
}
