package ru.bmstu.lab1.task_8;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.bmstu.lab1.ConsoleTestSupport.runTask;

import org.junit.jupiter.api.Test;

/**
 * Проверки решения задачи 8.
 */
class Task8Test {

    @Test
    void shouldFilterPositivesAndNegativesIgnoringZeros() {
        String input = "5\n3 -1 0 5 -2\n";
        String actual = runTask(input, () -> Task8.main(new String[0]));

        assertEquals("3 5\n-1 -2\n", actual);
    }

    @Test
    void shouldHandleOnlyPositivesAndNegatives() {
        String input = "4\n1 2 -3 -4\n";
        String actual = runTask(input, () -> Task8.main(new String[0]));

        assertEquals("1 2\n-3 -4\n", actual);
    }

    @Test
    void shouldHandleOnlyPositives() {
        String input = "3\n1 2 3\n";
        String actual = runTask(input, () -> Task8.main(new String[0]));

        assertEquals("1 2 3\n\n", actual);
    }

    @Test
    void shouldHandleOnlyNegatives() {
        String input = "3\n-1 -2 -3\n";
        String actual = runTask(input, () -> Task8.main(new String[0]));

        assertEquals("\n-1 -2 -3\n", actual);
    }

    @Test
    void shouldHandleOnlyZeros() {
        String input = "3\n0 0 0\n";
        String actual = runTask(input, () -> Task8.main(new String[0]));

        assertEquals("\n\n", actual);
    }
}
