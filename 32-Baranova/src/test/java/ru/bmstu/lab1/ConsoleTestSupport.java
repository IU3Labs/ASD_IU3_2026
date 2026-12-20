package ru.bmstu.lab1;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * Вспомогательный класс для проверки консольного ввода и вывода.
 */
public final class ConsoleTestSupport {

    private ConsoleTestSupport() {
    }

    /**
     * Запускает задачу с заданным вводом и возвращает её вывод.
     *
     * @param input входные данные
     * @param task выполняемая задача
     * @return результат работы задачи
     */
    public static String runTask(String input, Runnable task) {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(out, true, StandardCharsets.UTF_8));
            task.run();
            return out.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }
}
