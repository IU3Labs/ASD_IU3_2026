
package ru.bmstu.lab02;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class TopK {

    private TopK() {
        // Utility class
    }

    // Returns the k smallest elements in ascending order.
    // Time complexity: O(n log k)
    public static <T> List<T> topK(
            List<T> input,
            int k,
            Comparator<? super T> comparator) {

        Objects.requireNonNull(input, "Input list cannot be null");
        Objects.requireNonNull(comparator, "Comparator cannot be null");

        if (k < 0 || k > input.size()) {
            throw new IllegalArgumentException(
                    "k must be between 0 and input size");
        }

        if (k == 0) {
            return new ArrayList<>();
        }

        // Max-Heap: the largest selected element stays at the root.
        PriorityQueueCustom<T> heap =
                new PriorityQueueCustom<>(comparator.reversed());

        for (T element : input) {
            Objects.requireNonNull(element, "Input cannot contain null");

            if (heap.size() < k) {
                heap.add(element);
            } else if (comparator.compare(element, heap.peek()) < 0) {
                heap.poll();
                heap.add(element);
            }
        }

        // Extract selected elements and sort in ascending order.
        List<T> result = new ArrayList<>();

        while (!heap.isEmpty()) {
            result.add(heap.poll());
        }

        result.sort(comparator);

        return result;
    }

    // Convenience method for naturally ordered elements.
    public static <T extends Comparable<? super T>> List<T> topK(
            List<T> input, int k) {

        return topK(input, k, Comparator.naturalOrder());
    }
}
