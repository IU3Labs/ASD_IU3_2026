package ru.bmstu.lab1;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import ru.bmstu.lab1.task_9.Task9;
import ru.bmstu.lab1.task_19.Task19;
import ru.bmstu.lab1.task_34.Task34;
import ru.bmstu.lab1.task_39.Task39;
import ru.bmstu.lab1.task_42.Task42;
import ru.bmstu.lab1.task_57.Task57;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ConsoleTest {
    private String run(String text, Runnable main) {
        InputStream savedIn = System.in;
        PrintStream savedOut = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(text.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(buffer, false, StandardCharsets.UTF_8));
            main.run();
            return buffer.toString(StandardCharsets.UTF_8).trim();
        } finally {
            System.setIn(savedIn);
            System.setOut(savedOut);
        }
    }

    @Test void shouldPrintSortedAnswer() {
        assertEquals("YES", run("4 -2 0 0 5", () -> Task9.main(new String[0])));
        assertEquals("NO", run("3 1 4 2", () -> Task9.main(new String[0])));
    }

    @Test void shouldPrintMergedArray() {
        assertEquals("-2 1 1 3 5", run("2 3 1 3 -2 1 5", () -> Task19.main(new String[0])));
    }

    @Test void shouldPrintMaxSum() {
        assertEquals("-2", run("4 -8 -2 -5 -3", () -> Task34.main(new String[0])));
    }

    @Test void shouldPrintRotatedArray() {
        assertEquals("3 4 1 2", run("4 1 2 3 4 6", () -> Task39.main(new String[0])));
    }

    @Test void shouldPrintInsertedValue() {
        assertEquals("1 3 3 5", run("3 1 3 5 3", () -> Task42.main(new String[0])));
    }

    @Test void shouldPrintSpiral() {
        assertEquals("1 2 3 6 5 4", run("2 3 1 2 3 4 5 6", () -> Task57.main(new String[0])));
    }
}
