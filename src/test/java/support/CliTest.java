package support;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Constructor;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

/** Вспомогательная проверка запуска каждого решения через стандартные потоки. */
public final class CliTest {
    private CliTest() {}

    public static void assertCliAndConstructor(Class<?> taskClass, String input, String expected) throws Exception {
        Constructor<?> constructor = taskClass.getDeclaredConstructor();
        constructor.setAccessible(true);
        constructor.newInstance();

        var oldIn = System.in;
        var oldOut = System.out;
        var bytes = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(bytes, true, StandardCharsets.UTF_8));
            taskClass.getMethod("main", String[].class).invoke(null, (Object) new String[0]);
        } finally {
            System.setIn(oldIn);
            System.setOut(oldOut);
        }
        String actual = bytes.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(taskClass.getSimpleName() + ": expected <" + expected + "> but was <" + actual + ">");
        }
    }
}
