package ru.bmstu.lab1.task_12;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.bmstu.lab1.ConsoleTestSupport.runTask;

import org.junit.jupiter.api.Test;

/**
 * Проверки решения задачи 12.
 */
class Task12Test {

    @Test
    void shouldReturnIndicesWhenPairExists() {
        String input = "4\n10 15 3 7\n10\n";
        String actual = runTask(input, () -> Task12.main(new String[0])).trim();

        assertEquals("2 3", actual);
    }

    @Test
    void shouldReturnMinusOneWhenNoPairExists() {
        String input = "3\n1 2 3\n10\n";
        String actual = runTask(input, () -> Task12.main(new String[0])).trim();

        assertEquals("-1 -1", actual);
    }

    @Test
    void shouldChooseSmallestFirstIndex() {
        String input = "5\n1 2 3 4 5\n6\n";
        String actual = runTask(input, () -> Task12.main(new String[0])).trim();

        assertEquals("0 4", actual);
    }

    @Test
    void shouldChooseSmallestSecondIndex() {
        String input = "5\n2 5 5 1 3\n7\n";
        String actual = runTask(input, () -> Task12.main(new String[0])).trim();

        assertEquals("0 1", actual);
    }

    @Test
    void shouldHandleNegativeNumbers() {
        String input = "4\n-5 7 -2 9\n2\n";
        String actual = runTask(input, () -> Task12.main(new String[0])).trim();

        assertEquals("0 1", actual);
    }

    @Test
    void shouldHandleLargeNumbers() {
        String input = "4\n2147483647 1 -2147483648 2\n-1\n";
        String actual = runTask(input, () -> Task12.main(new String[0])).trim();

        assertEquals("0 2", actual);
    }

    @Test
    void shouldAvoidIntegerOverflow() {
        String input = "2\n2147483647 2147483647\n-2\n";
        String actual = runTask(input, () -> Task12.main(new String[0])).trim();

        assertEquals("-1 -1", actual);
    }
}
