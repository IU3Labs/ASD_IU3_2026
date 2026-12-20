package ru.bmstu.lab1;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;
import java.util.stream.Stream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class Lab1ConsoleTest {

    @ParameterizedTest
    @MethodSource("examples")
    void printsExpectedResult(Consumer<String[]> main, String input, String expected) {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (PrintStream captured = new PrintStream(output, false, StandardCharsets.UTF_8)) {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(captured);
            main.accept(new String[0]);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }

        String actual = output.toString(StandardCharsets.UTF_8).replace(System.lineSeparator(), "\n");
        Assertions.assertEquals(expected + "\n", actual);
    }

    private static Stream<Arguments> examples() {
        return Stream.of(
                example(Task1::main, "3 8 -2 5", "-2 8"),
                example(Task2::main, "4 3 2 3 1 3", "0"),
                example(Task3::main, "4 3 2 3 1 3", "2"),
                example(Task4::main, "4 3 2 3 1 3", "0 2"),
                example(Task13::main, "4 3 2 3 1", "1 2 3 3"),
                example(Task14::main, "4 3 2 3 1", "3 3 2 1"),
                example(Task15::main, "5 5 4 3 2 1", "1 2 3 4 5\n10"),
                example(Task16::main, "5 2 -2 1 -1 0", "0 -1 1 -2 2"),
                example(Task25::main, "2 2147483647 2147483647", "4294967294"),
                example(Task26::main, "2 -2 3", "1000000001"),
                example(Task27::main, "2 -2147483648 -2147483648", "9223372036854775808"),
                example(Task28::main, "2 1 2", "1.5"),
                example(Task37::main, "3 1 2 3", "3 2 1"),
                example(Task38::main, "4 1 2 3 4 -1", "4 1 2 3"),
                example(Task40::main, "6 1 1 2 2 2 3", "1 2 3"),
                example(Task49::main, "1 2 2147483647 2147483647", "4294967294"),
                example(Task50::main, "2 1 2147483647 2147483647", "4294967294"),
                example(Task51::main, "2 2 -4 -1 0 -2", "-1 0"),
                example(Task52::main, "2 2 -4 -1 0 -2", "-4 -2"));
    }

    private static Arguments example(Consumer<String[]> main, String input, String expected) {
        return Arguments.of(main, input, expected);
    }
}
