package ru.bmstu.lab2;

import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.Objects;

/** Binary heap backed by a dynamically growing array. */
public final class PriorityQueueCustom<T> {
    private static final int INITIAL_CAPACITY = 16;
    private Object[] data = new Object[INITIAL_CAPACITY];
    private int size;
    private final Comparator<? super T> comparator;

    /** Creates a min-heap ordered by Comparable. */
    public PriorityQueueCustom() {
        this(null);
    }

    /** Creates a heap with the given comparator or natural order if null. */
    public PriorityQueueCustom(Comparator<? super T> comparator) {
        this.comparator = comparator;
    }

    /** Inserts an element, performing logarithmic sift-up after any required growth. */
    public void add(T item) {
        Objects.requireNonNull(item);
        if (size == data.length) {
            Object[] next = new Object[data.length * 2];
            System.arraycopy(data, 0, next, 0, size);
            data = next;
        }
        data[size] = item;
        siftUp(size++);
    }

    /** Returns and removes the highest-priority element. */
    public T poll() {
        T result = peek();
        data[0] = data[--size];
        data[size] = null;
        if (size > 0) {
            siftDown(0);
        }
        return result;
    }

    /** Returns the highest-priority element without removing it. */
    public T peek() {
        if (size == 0) {
            throw new NoSuchElementException("Empty heap");
        }
        return value(0);
    }

    /** Returns the number of elements. */
    public int size() {
        return size;
    }

    /** Checks whether the heap is empty. */
    public boolean isEmpty() {
        return size == 0;
    }

    private void siftUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (compare(value(parent), value(i)) <= 0) {
                break;
            }
            swap(i, parent);
            i = parent;
        }
    }

    private void siftDown(int i) {
        while (i < size / 2) {
            int child = 2 * i + 1;
            if (child + 1 < size && compare(value(child + 1), value(child)) < 0) {
                child++;
            }
            if (compare(value(i), value(child)) <= 0) {
                break;
            }
            swap(i, child);
            i = child;
        }
    }

    private void swap(int i, int j) {
        Object temporary = data[i];
        data[i] = data[j];
        data[j] = temporary;
    }

    @SuppressWarnings("unchecked")
    private T value(int i) {
        return (T) data[i];
    }

    @SuppressWarnings("unchecked")
    private int compare(T a, T b) {
        if (comparator != null) {
            return comparator.compare(a, b);
        }
        return ((Comparable<? super T>) a).compareTo(b);
    }
}
