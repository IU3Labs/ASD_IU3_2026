
package ru.bmstu.lab02;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TopKTest {

    @Test
    void shouldReturnThreeSmallestElements() {
        List<Integer> input =
                Arrays.asList(8, 3, 10, 1, 5, 2);

        assertEquals(
                Arrays.asList(1, 2, 3),
                TopK.topK(input, 3)
        );
    }

    @Test
    void shouldReturnAllElementsWhenKEqualsSize() {
        List<Integer> input =
                Arrays.asList(5, 2, 8, 1);

        assertEquals(
                Arrays.asList(1, 2, 5, 8),
                TopK.topK(input, 4)
        );
    }

    @Test
    void shouldReturnEmptyListWhenKIsZero() {
        List<Integer> input =
                Arrays.asList(5, 2, 8);

        assertTrue(TopK.topK(input, 0).isEmpty());
    }

    @Test
    void shouldReturnSingleSmallestElement() {
        List<Integer> input =
                Arrays.asList(9, 4, 7, 2, 6);

        assertEquals(
                Collections.singletonList(2),
                TopK.topK(input, 1)
        );
    }

    @Test
    void shouldHandleNegativeNumbers() {
        List<Integer> input =
                Arrays.asList(-5, 10, -20, 0, 3);

        assertEquals(
                Arrays.asList(-20, -5, 0),
                TopK.topK(input, 3)
        );
    }

    @Test
    void shouldHandleDuplicateElements() {
        List<Integer> input =
                Arrays.asList(4, 2, 2, 1, 3, 1);

        assertEquals(
                Arrays.asList(1, 1, 2),
                TopK.topK(input, 3)
        );
    }

    @Test
    void shouldThrowExceptionWhenKIsNegative() {
        List<Integer> input =
                Arrays.asList(1, 2, 3);

        assertThrows(
                IllegalArgumentException.class,
                () -> TopK.topK(input, -1)
        );
    }

    @Test
    void shouldThrowExceptionWhenKIsTooLarge() {
        List<Integer> input =
                Arrays.asList(1, 2, 3);

        assertThrows(
                IllegalArgumentException.class,
                () -> TopK.topK(input, 4)
        );
    }

    @Test
    void shouldWorkWithEmptyInputAndZeroK() {
        List<Integer> input = Collections.emptyList();

        assertTrue(TopK.topK(input, 0).isEmpty());
    }

    @Test
    void shouldThrowExceptionForNullInput() {
        assertThrows(
                NullPointerException.class,
                () -> TopK.topK(null, 1)
        );
    }

    @Test
    void shouldNotModifyOriginalList() {
        List<Integer> input =
                Arrays.asList(7, 3, 9, 1, 5);

        List<Integer> original =
                Arrays.asList(7, 3, 9, 1, 5);

        TopK.topK(input, 3);

        assertEquals(original, input);
    }

    @Test
    void shouldMatchResultOfSorting() {
        List<Integer> input =
                Arrays.asList(15, 3, 8, 1, 12, 4, 9, 2);

        List<Integer> expected =
                Arrays.asList(1, 2, 3, 4);

        assertEquals(expected, TopK.topK(input, 4));
    }
}
