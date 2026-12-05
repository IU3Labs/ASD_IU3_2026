package ru.bmstu.lab01;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
import static org.junit.jupiter.params.provider.Arguments.arguments;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.stream.Stream;
import org.junit.jupiter.api.parallel.Isolated;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import ru.bmstu.lab01.task_49.Task49;
import ru.bmstu.lab01.task_50.Task50;
import ru.bmstu.lab01.task_51.Task51;
import ru.bmstu.lab01.task_52.Task52;
import ru.bmstu.lab01.task_54.Task54;
import ru.bmstu.lab01.task_55.Task55;
import ru.bmstu.lab01.task_58.Task58;
import ru.bmstu.lab01.task_59.Task59;

/** Проверяет ввод и вывод через точки входа задач ЛР1. */
@Isolated
class MatrixConsoleTest {
    @ParameterizedTest(name = "{0}")
    @MethodSource("validInputs")
    void shouldPrintExactAnswer(String scenario, Consumer<String[]> main, String input, String expected) {
        assertEquals(expected.replace("\n", System.lineSeparator()), runMain(main, input));
    }

    private static Stream<Arguments> validInputs() {
        return Stream.of(
                arguments("49: суммы строк и пробельные разделители", (Consumer<String[]>) Task49::main,
                        "3 2\r\n2147483647\t2147483647\r\n2 -3\r\n-2147483648 -2147483648",
                        "4294967294 -1 -4294967296\n"),
                arguments("50: суммы столбцов за границами int", (Consumer<String[]>) Task50::main,
                        "2 3\n2147483647 -2147483648 7\n2147483647 -2147483648 -10\n",
                        "4294967294 -4294967296 -3\n"),
                arguments("51: максимумы строк с отрицательными числами", (Consumer<String[]>) Task51::main,
                        "3 2\n7 -2\n-5 -5\n-9 -6\n", "7 -5 -6\n"),
                arguments("52: минимумы столбцов в разных строках", (Consumer<String[]>) Task52::main,
                        "3 2\n4 3\n8 0\n-2 2\n", "-2 0\n"),
                arguments("54: главная диагональ с суммой ниже int", (Consumer<String[]>) Task54::main,
                        "3 3\n-2147483648 7 11\n4 -3 8\n13 9 -2147483648\n", "-4294967299\n"),
                arguments("55: побочная диагональ с суммой выше int", (Consumer<String[]>) Task55::main,
                        "3 3\n1 2 2147483647\n9 5 4\n2147483647 8 6\n", "4294967299\n"),
                arguments("58: две строки заполнены справа налево", (Consumer<String[]>) Task58::main,
                        "4 3\n", "1 2 3\n6 5 4\n7 8 9\n12 11 10\n"),
                arguments("58: один столбец, каждое число с новой строки", (Consumer<String[]>) Task58::main,
                        "3 1\n", "1\n2\n3\n"),
                arguments("59: точный определитель за пределами long", (Consumer<String[]>) Task59::main,
                        "3 3\n2000000000 -2000000000 -2000000000\n"
                                + "-2000000000 2000000000 -2000000000\n"
                                + "-2000000000 -2000000000 2000000000\n",
                        "-32000000000000000000000000000\n"));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("invalidDimensions")
    void shouldRejectInvalidDimensions(String scenario, Consumer<String[]> main, String input) {
        assertThrowsExactly(IllegalArgumentException.class, () -> runMain(main, input));
    }

    private static Stream<Arguments> invalidDimensions() {
        return Stream.of(
                arguments("49: нулевая высота", (Consumer<String[]>) Task49::main, "0 2"),
                arguments("49: нулевая ширина", (Consumer<String[]>) Task49::main, "2 0"),
                arguments("50: отрицательная высота", (Consumer<String[]>) Task50::main, "-2 1"),
                arguments("50: нулевая ширина", (Consumer<String[]>) Task50::main, "2 0"),
                arguments("51: нулевая высота", (Consumer<String[]>) Task51::main, "0 3"),
                arguments("51: отрицательная ширина", (Consumer<String[]>) Task51::main, "2 -1"),
                arguments("52: отрицательная высота", (Consumer<String[]>) Task52::main, "-1 3"),
                arguments("52: нулевая ширина", (Consumer<String[]>) Task52::main, "3 0"),
                arguments("54: нулевая высота", (Consumer<String[]>) Task54::main, "0 2"),
                arguments("54: отрицательная ширина", (Consumer<String[]>) Task54::main, "2 -1"),
                arguments("54: матрица шире, чем выше", (Consumer<String[]>) Task54::main, "2 3\n1 2 3\n4 5 6"),
                arguments("55: отрицательная высота", (Consumer<String[]>) Task55::main, "-1 2"),
                arguments("55: нулевая ширина", (Consumer<String[]>) Task55::main, "2 0"),
                arguments("55: матрица выше, чем шире", (Consumer<String[]>) Task55::main, "3 2\n1 2\n3 4\n5 6"),
                arguments("58: нулевая высота", (Consumer<String[]>) Task58::main, "0 2"),
                arguments("59: высота отлична от трёх", (Consumer<String[]>) Task59::main, "2 3"),
                arguments("59: ширина отлична от трёх", (Consumer<String[]>) Task59::main, "3 4"));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("invalidTokens")
    void shouldRejectInvalidTokens(
            String scenario, Consumer<String[]> main, String input, Class<? extends RuntimeException> error) {
        assertThrowsExactly(error, () -> runMain(main, input));
    }

    private static Stream<Arguments> invalidTokens() {
        return Stream.of(
                arguments("49: нечисловой элемент", (Consumer<String[]>) Task49::main, "1 3\n2 x 5",
                        InputMismatchException.class),
                arguments("50: не хватает элемента", (Consumer<String[]>) Task50::main, "2 2\n1 2\n3",
                        NoSuchElementException.class),
                arguments("52: элемент выше int", (Consumer<String[]>) Task52::main, "1 2\n0 2147483648",
                        InputMismatchException.class),
                arguments("58: не указана ширина", (Consumer<String[]>) Task58::main, "4",
                        NoSuchElementException.class),
                arguments("59: не хватает последнего элемента", (Consumer<String[]>) Task59::main,
                        "3 3\n1 0 0\n0 1 0\n0 0", NoSuchElementException.class));
    }

    private static String runMain(Consumer<String[]> main, String input) {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();

        try (PrintStream captured = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(captured);
            main.accept(new String[0]);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }

        return buffer.toString(StandardCharsets.UTF_8);
    }
}
