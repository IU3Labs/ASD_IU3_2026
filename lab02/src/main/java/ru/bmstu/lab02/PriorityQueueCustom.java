
package ru.bmstu.lab02;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.NoSuchElementException;

public class PriorityQueueCustom<T> {

    private static final int DEFAULT_CAPACITY = 10;

    private Object[] elements;
    private int size;

    private final Comparator<? super T> comparator;

    // Default constructor: Min-Heap
    public PriorityQueueCustom() {
        this((first, second) -> {
            @SuppressWarnings("unchecked")
            Comparable<? super T> comparable =
                    (Comparable<? super T>) first;

            return comparable.compareTo(second);
        });
    }

    // Constructor with custom comparator
    public PriorityQueueCustom(Comparator<? super T> comparator) {
        this.elements = new Object[DEFAULT_CAPACITY];
        this.size = 0;
        this.comparator = Objects.requireNonNull(comparator);
    }

    // Add an element: O(log n) amortized
    public void add(T element) {
        Objects.requireNonNull(element, "Element cannot be null");

        ensureCapacity();

        elements[size] = element;
        siftUp(size);
        size++;
    }

    // Return the highest-priority element without removing it: O(1)
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Priority queue is empty");
        }

        return elementAt(0);
    }

    // Remove and return the highest-priority element: O(log n)
    public T poll() {
        if (isEmpty()) {
            throw new NoSuchElementException("Priority queue is empty");
        }

        T result = elementAt(0);

        elements[0] = elements[size - 1];
        elements[size - 1] = null;
        size--;

        if (!isEmpty()) {
            siftDown(0);
        }

        return result;
    }

    // Remove the first matching element: O(n)
    public boolean remove(T item) {
        int index = -1;

        for (int i = 0; i < size; i++) {
            if (Objects.equals(elements[i], item)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            return false;
        }

        int lastIndex = size - 1;

        if (index == lastIndex) {
            elements[lastIndex] = null;
            size--;
            return true;
        }

        elements[index] = elements[lastIndex];
        elements[lastIndex] = null;
        size--;

        if (index > 0) {
            int parentIndex = (index - 1) / 2;

            if (comparator.compare(
                    elementAt(index), elementAt(parentIndex)) < 0) {
                siftUp(index);
                return true;
            }
        }

        siftDown(index);
        return true;
    }

    // Number of elements: O(1)
    public int size() {
        return size;
    }

    // Check whether the queue is empty: O(1)
    public boolean isEmpty() {
        return size == 0;
    }

    // Restore heap property upwards
    private void siftUp(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) / 2;

            T current = elementAt(index);
            T parent = elementAt(parentIndex);

            if (comparator.compare(current, parent) >= 0) {
                break;
            }

            swap(index, parentIndex);
            index = parentIndex;
        }
    }

    // Restore heap property downwards
    private void siftDown(int index) {
        while (true) {
            int leftChild = 2 * index + 1;
            int rightChild = 2 * index + 2;
            int highestPriority = index;

            if (leftChild < size &&
                    comparator.compare(
                            elementAt(leftChild),
                            elementAt(highestPriority)) < 0) {
                highestPriority = leftChild;
            }

            if (rightChild < size &&
                    comparator.compare(
                            elementAt(rightChild),
                            elementAt(highestPriority)) < 0) {
                highestPriority = rightChild;
            }

            if (highestPriority == index) {
                break;
            }

            swap(index, highestPriority);
            index = highestPriority;
        }
    }

    // Automatically increase array capacity
    private void ensureCapacity() {
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }
    }

    // Get an element from the internal array
    @SuppressWarnings("unchecked")
    private T elementAt(int index) {
        return (T) elements[index];
    }

    // Swap two elements
    private void swap(int firstIndex, int secondIndex) {
        Object temp = elements[firstIndex];
        elements[firstIndex] = elements[secondIndex];
        elements[secondIndex] = temp;
    }
}
