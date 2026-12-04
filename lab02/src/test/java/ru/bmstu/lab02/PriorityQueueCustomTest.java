
package ru.bmstu.lab02;

import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class PriorityQueueCustomTest {

    @Test
    void newQueueShouldBeEmpty() {
        PriorityQueueCustom<Integer> queue = new PriorityQueueCustom<>();

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    @Test
    void addShouldIncreaseSize() {
        PriorityQueueCustom<Integer> queue = new PriorityQueueCustom<>();

        queue.add(10);
        queue.add(20);

        assertEquals(2, queue.size());
    }

    @Test
    void peekShouldReturnMinimumElement() {
        PriorityQueueCustom<Integer> queue = new PriorityQueueCustom<>();

        queue.add(30);
        queue.add(10);
        queue.add(20);

        assertEquals(10, queue.peek());
    }

    @Test
    void peekShouldNotRemoveElement() {
        PriorityQueueCustom<Integer> queue = new PriorityQueueCustom<>();

        queue.add(5);

        assertEquals(5, queue.peek());
        assertEquals(1, queue.size());
    }

    @Test
    void pollShouldReturnElementsInAscendingOrder() {
        PriorityQueueCustom<Integer> queue = new PriorityQueueCustom<>();

        queue.add(40);
        queue.add(10);
        queue.add(30);
        queue.add(20);

        assertEquals(10, queue.poll());
        assertEquals(20, queue.poll());
        assertEquals(30, queue.poll());
        assertEquals(40, queue.poll());
    }

    @Test
    void pollShouldDecreaseSize() {
        PriorityQueueCustom<Integer> queue = new PriorityQueueCustom<>();

        queue.add(10);
        queue.add(20);

        queue.poll();

        assertEquals(1, queue.size());
    }

    @Test
    void pollShouldThrowExceptionWhenEmpty() {
        PriorityQueueCustom<Integer> queue = new PriorityQueueCustom<>();

        assertThrows(NoSuchElementException.class, queue::poll);
    }

    @Test
    void peekShouldThrowExceptionWhenEmpty() {
        PriorityQueueCustom<Integer> queue = new PriorityQueueCustom<>();

        assertThrows(NoSuchElementException.class, queue::peek);
    }

    @Test
    void addShouldRejectNull() {
        PriorityQueueCustom<Integer> queue = new PriorityQueueCustom<>();

        assertThrows(NullPointerException.class, () -> queue.add(null));
    }

    @Test
    void addShouldResizeArrayAutomatically() {
        PriorityQueueCustom<Integer> queue = new PriorityQueueCustom<>();

        for (int i = 20; i >= 1; i--) {
            queue.add(i);
        }

        assertEquals(20, queue.size());

        for (int i = 1; i <= 20; i++) {
            assertEquals(i, queue.poll());
        }
    }

    @Test
    void maxHeapShouldReturnLargestElementFirst() {
        PriorityQueueCustom<Integer> queue =
                new PriorityQueueCustom<>(Comparator.reverseOrder());

        queue.add(10);
        queue.add(30);
        queue.add(20);

        assertEquals(30, queue.poll());
        assertEquals(20, queue.poll());
        assertEquals(10, queue.poll());
    }

    @Test
    void removeShouldDeleteRootElement() {
        PriorityQueueCustom<Integer> queue = new PriorityQueueCustom<>();

        queue.add(5);
        queue.add(10);
        queue.add(15);

        assertTrue(queue.remove(5));
        assertEquals(10, queue.peek());
        assertEquals(2, queue.size());
    }

    @Test
    void removeShouldDeleteMiddleElement() {
        PriorityQueueCustom<Integer> queue = new PriorityQueueCustom<>();

        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);
        queue.add(50);

        assertTrue(queue.remove(30));
        assertEquals(4, queue.size());

        assertEquals(10, queue.poll());
        assertEquals(20, queue.poll());
        assertEquals(40, queue.poll());
        assertEquals(50, queue.poll());
    }

    @Test
    void removeShouldReturnFalseWhenElementNotFound() {
        PriorityQueueCustom<Integer> queue = new PriorityQueueCustom<>();

        queue.add(10);
        queue.add(20);

        assertFalse(queue.remove(99));
        assertEquals(2, queue.size());
    }

    @Test
    void removeShouldWorkOnEmptyQueue() {
        PriorityQueueCustom<Integer> queue = new PriorityQueueCustom<>();

        assertFalse(queue.remove(10));
        assertTrue(queue.isEmpty());
    }

    @Test
    void removeShouldDeleteOnlyFirstMatchingElement() {
        PriorityQueueCustom<Integer> queue = new PriorityQueueCustom<>();

        queue.add(10);
        queue.add(10);
        queue.add(20);

        assertTrue(queue.remove(10));
        assertEquals(2, queue.size());

        assertEquals(10, queue.poll());
        assertEquals(20, queue.poll());
    }

    @Test
    void queueShouldWorkWithNegativeNumbers() {
        PriorityQueueCustom<Integer> queue = new PriorityQueueCustom<>();

        queue.add(-5);
        queue.add(10);
        queue.add(-20);
        queue.add(0);

        assertEquals(-20, queue.poll());
        assertEquals(-5, queue.poll());
        assertEquals(0, queue.poll());
        assertEquals(10, queue.poll());
    }

    @Test
    void queueShouldBecomeEmptyAfterRemovingAllElements() {
        PriorityQueueCustom<Integer> queue = new PriorityQueueCustom<>();

        queue.add(3);
        queue.add(1);
        queue.add(2);

        queue.poll();
        queue.poll();
        queue.poll();

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }
}
