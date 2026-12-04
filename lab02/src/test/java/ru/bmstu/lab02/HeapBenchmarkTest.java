
package ru.bmstu.lab02;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HeapBenchmarkTest {

    private static final int ELEMENT_COUNT = 100_000;

    @Test
    void compareMinHeapAndMaxHeapPerformance() {

        List<Integer> numbers = new ArrayList<>();
        Random random = new Random(42);

        for (int i = 0; i < ELEMENT_COUNT; i++) {
            numbers.add(random.nextInt(1_000_000));
        }

        // Warm-up JVM
        runMinHeap(numbers);
        runMaxHeap(numbers);

        // Measure Min-Heap
        long minStart = System.nanoTime();
        long minSum = runMinHeap(numbers);
        long minTime = System.nanoTime() - minStart;

        // Measure Max-Heap
        long maxStart = System.nanoTime();
        long maxSum = runMaxHeap(numbers);
        long maxTime = System.nanoTime() - maxStart;

        assertEquals(minSum, maxSum);

        System.out.println("\n===== HEAP BENCHMARK =====");
        System.out.println("Elements: " + ELEMENT_COUNT);
        System.out.println("Min-Heap time: " + minTime / 1_000_000.0 + " ms");
        System.out.println("Max-Heap time: " + maxTime / 1_000_000.0 + " ms");
        System.out.println("==========================");
    }

    private long runMinHeap(List<Integer> numbers) {

        PriorityQueueCustom<Integer> heap =
                new PriorityQueueCustom<>();

        for (int number : numbers) {
            heap.add(number);
        }

        long sum = 0;

        while (!heap.isEmpty()) {
            sum += heap.poll();
        }

        return sum;
    }

    private long runMaxHeap(List<Integer> numbers) {

        PriorityQueueCustom<Integer> heap =
                new PriorityQueueCustom<>(Comparator.reverseOrder());

        for (int number : numbers) {
            heap.add(number);
        }

        long sum = 0;

        while (!heap.isEmpty()) {
            sum += heap.poll();
        }

        return sum;
    }
}
