package ru.bmstu.lab01.task_59;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.params.provider.Arguments.arguments;

import java.math.BigInteger;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/** Проверяет определитель матрицы 3×3 и допустимую форму входа. */
class Task59Test {
    @Test
    void shouldReturnOneForIdentityMatrix() {
        int[][] matrix = {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};

        assertEquals(BigInteger.ONE, Task59.solve(matrix));
    }

    @Test
    void shouldCalculateNegativeDeterminantOfDenseMatrix() {
        int[][] matrix = {{2, -3, 5}, {7, 11, -13}, {17, -19, 23}};

        assertEquals(BigInteger.valueOf(-442), Task59.solve(matrix));
    }

    @Test
    void shouldChangeSignWhenTwoRowsAreSwapped() {
        int[][] matrix = {{7, 11, -13}, {2, -3, 5}, {17, -19, 23}};

        assertEquals(BigInteger.valueOf(442), Task59.solve(matrix));
    }

    @Test
    void shouldReturnZeroForNonIdenticalDependentRows() {
        int[][] matrix = {{2, -1, 3}, {4, 2, -2}, {6, 1, 1}};

        assertEquals(BigInteger.ZERO, Task59.solve(matrix));
    }

    @Test
    void shouldSubtractLargeProductsExactly() {
        int diagonal = Integer.MAX_VALUE;
        int other = diagonal - 1;
        int[][] matrix = {{diagonal, other, other}, {other, diagonal, other}, {other, other, diagonal}};

        // det(I + other * J) = 1 + 3 * other, где J заполнена единицами.
        assertEquals(BigInteger.valueOf(6_442_450_939L), Task59.solve(matrix));
    }

    @Test
    void shouldKeepPositiveDeterminantAboveLongRange() {
        int value = Integer.MAX_VALUE;
        int[][] matrix = {{value, 0, 0}, {0, value, 0}, {0, 0, value}};

        assertEquals(BigInteger.valueOf(value).pow(3), Task59.solve(matrix));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("invalidMatrices")
    void shouldRejectMatrixOtherThanThreeByThree(String scenario, int[][] matrix) {
        assertThrows(IllegalArgumentException.class, () -> Task59.solve(matrix));
    }

    private static Stream<Arguments> invalidMatrices() {
        return Stream.of(
                arguments("отсутствует матрица", null),
                arguments("две строки", new int[2][3]),
                arguments("четыре строки", new int[4][3]),
                arguments("четыре столбца", new int[3][4]),
                arguments("первая строка короче", new int[][] {{1, 2}, {3, 4, 5}, {6, 7, 8}}),
                arguments("последняя строка отсутствует", new int[][] {{1, 2, 3}, {4, 5, 6}, null}),
                arguments("последняя строка длиннее", new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9, 0}}));
    }
}
