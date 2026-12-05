package ru.bmstu.lab01.task_58;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.IntStream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/** Проверяет размеры и порядок заполнения матрицы змейкой. */
class Task58Test {
    @ParameterizedTest(name = "{0}×{1}")
    @CsvSource({"1, 1", "1, 5", "5, 1", "4, 7", "7, 4", "200, 499"})
    void shouldFillEveryRowInAlternatingOrder(int rows, int columns) {
        int[][] actual = Task58.solve(rows, columns);

        assertEquals(rows, actual.length);
        for (int row = 0; row < rows; row++) {
            boolean leftToRight = row % 2 == 0;
            int first = leftToRight ? row * columns + 1 : (row + 1) * columns;
            int step = leftToRight ? 1 : -1;
            int[] expected = IntStream.range(0, columns)
                    .map(offset -> first + step * offset)
                    .toArray();
            assertArrayEquals(expected, actual[row], "Строка " + (row + 1));
        }
    }

    @ParameterizedTest(name = "{0}×{1}")
    @CsvSource({"0, 2", "2, 0", "-1, 2", "2, -1", "32768, 65536"})
    void shouldRejectInvalidDimensions(int rows, int columns) {
        assertThrows(IllegalArgumentException.class, () -> Task58.solve(rows, columns));
    }
}
