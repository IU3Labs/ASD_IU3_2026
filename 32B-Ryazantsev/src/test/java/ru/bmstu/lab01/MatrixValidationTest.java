package ru.bmstu.lab01;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.params.provider.Arguments.arguments;

import java.util.function.Consumer;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import ru.bmstu.lab01.task_49.Task49;
import ru.bmstu.lab01.task_50.Task50;
import ru.bmstu.lab01.task_51.Task51;
import ru.bmstu.lab01.task_52.Task52;
import ru.bmstu.lab01.task_54.Task54;
import ru.bmstu.lab01.task_55.Task55;

/** Проверяет форму матриц, переданных напрямую в методы solve. */
class MatrixValidationTest {
    @ParameterizedTest(name = "Задача {0}")
    @MethodSource("matrixSolvers")
    void shouldRejectMissingOrRaggedMatrix(int task, Consumer<int[][]> solve) {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> solve.accept(null), "отсутствует матрица"),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> solve.accept(new int[0][]), "нет строк"),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> solve.accept(new int[][] {null}), "первая строка отсутствует"),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> solve.accept(new int[][] {{}}), "первая строка пуста"),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> solve.accept(new int[][] {{1, 2}, null}), "вторая строка отсутствует"),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> solve.accept(new int[][] {{1, 2}, {3}}), "вторая строка короче"),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> solve.accept(new int[][] {{1, 2}, {3, 4, 5}}), "вторая строка длиннее"));
    }

    private static Stream<Arguments> matrixSolvers() {
        return Stream.concat(
                Stream.of(
                        arguments(49, (Consumer<int[][]>) Task49::solve),
                        arguments(50, (Consumer<int[][]>) Task50::solve),
                        arguments(51, (Consumer<int[][]>) Task51::solve),
                        arguments(52, (Consumer<int[][]>) Task52::solve)),
                diagonalSolvers());
    }

    @ParameterizedTest(name = "Задача {0}")
    @MethodSource("diagonalSolvers")
    void shouldRejectNonSquareMatrix(int task, Consumer<int[][]> solve) {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> solve.accept(new int[2][3]), "размер 2×3"),
                () -> assertThrows(IllegalArgumentException.class, () -> solve.accept(new int[3][2]), "размер 3×2"));
    }

    private static Stream<Arguments> diagonalSolvers() {
        return Stream.of(
                arguments(54, (Consumer<int[][]>) Task54::solve),
                arguments(55, (Consumer<int[][]>) Task55::solve));
    }
}
