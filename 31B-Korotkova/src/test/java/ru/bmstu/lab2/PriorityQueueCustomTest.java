package ru.bmstu.lab2;

import java.util.Comparator;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PriorityQueueCustomTest {
    @Test void shouldStartEmpty() {
        assertTrue(new PriorityQueueCustom<Integer>().isEmpty());
    }
    @Test void shouldPeekWithoutRemoval() {
        PriorityQueueCustom<Integer> q = new PriorityQueueCustom<>();
        q.add(4);
        assertEquals(4, q.peek());
        assertEquals(1, q.size());
    }
    @Test void shouldThrowOnEmptyPoll() {
        assertThrows(NoSuchElementException.class, () -> new PriorityQueueCustom<Integer>().poll());
    }
    @Test void shouldThrowOnEmptyPeek() {
        assertThrows(NoSuchElementException.class, () -> new PriorityQueueCustom<Integer>().peek());
    }
    @Test void shouldPollAscending() {
        PriorityQueueCustom<Integer> q = new PriorityQueueCustom<>();
        for (int x : new int[]{5, -2, 4, 0}) {
            q.add(x);
        }
        for (int x : new int[]{-2, 0, 4, 5}) {
            assertEquals(x, q.poll());
        }
    }
    @Test void shouldPollDescending() {
        PriorityQueueCustom<Integer> q = new PriorityQueueCustom<>(Comparator.reverseOrder());
        for (int x : new int[]{5, -2, 4, 0}) {
            q.add(x);
        }
        for (int x : new int[]{5, 4, 0, -2}) {
            assertEquals(x, q.poll());
        }
    }
    @Test void shouldPreserveDuplicates() {
        PriorityQueueCustom<Integer> q = new PriorityQueueCustom<>();
        q.add(7);
        q.add(7);
        assertEquals(7, q.poll());
        assertEquals(7, q.poll());
    }
    @Test void shouldGrowAndDrain() {
        PriorityQueueCustom<Integer> q = new PriorityQueueCustom<>();
        for (int i = 1000; i >= 0; i--) {
            q.add(i);
        }
        assertEquals(1001, q.size());
        for (int i = 0; i <= 1000; i++) {
            assertEquals(i, q.poll());
        }
        assertTrue(q.isEmpty());
    }
    @Test void shouldRejectNull() {
        assertThrows(NullPointerException.class, () -> new PriorityQueueCustom<Integer>().add(null));
    }
    @Test void shouldReuseAfterDrain() {
        PriorityQueueCustom<Integer> q = new PriorityQueueCustom<>();
        q.add(1);
        q.poll();
        q.add(2);
        assertFalse(q.isEmpty());
        assertEquals(2, q.poll());
    }
    @Test void shouldCompareStrings() {
        PriorityQueueCustom<String> q = new PriorityQueueCustom<>(Comparator.comparingInt(String::length));
        q.add("long");
        q.add("a");
        assertEquals("a", q.poll());
    }
}
