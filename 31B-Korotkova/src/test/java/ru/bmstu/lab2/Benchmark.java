package ru.bmstu.lab2;

import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.Random;

/** Reproducible timing comparison for lab 2. Run main outside unit tests. */
public final class Benchmark {
    private static volatile long sink;
    private static final int RUNS = 5;

    private Benchmark() {}

    /** Prints a Markdown table of timing results after two warmup cycles. */
    public static void main(String[] args) {
        System.out.println("| Структура | Операция | N | Среднее, мс |");
        System.out.println("|---|---|---:|---:|");
        for (int n : new int[]{10_000, 50_000, 100_000}) {
            Integer[] data = new Random(9).ints(n).boxed().toArray(Integer[]::new);
            measure("PriorityQueueCustom min", "add + poll", n, () -> customQueue(data, Comparator.naturalOrder()));
            measure("java.util.PriorityQueue min", "add + poll", n, () -> standardQueue(data));
            measure("PriorityQueueCustom max", "add + poll", n, () -> customQueue(data, Comparator.reverseOrder()));
            measure("HashMapCustom", "put + get", n, () -> customMap(data));
            measure("java.util.HashMap", "put + get", n, () -> standardMap(data));
        }
    }

    private static void measure(String name, String operation, int n, Runnable action) {
        action.run();
        action.run();
        long elapsed = 0;
        for (int i = 0; i < RUNS; i++) {
            long start = System.nanoTime();
            action.run();
            elapsed += System.nanoTime() - start;
        }
        System.out.printf(java.util.Locale.ROOT, "| %s | %s | %d | %.3f |%n",
            name, operation, n, elapsed / (RUNS * 1_000_000.0));
    }

    private static void customQueue(Integer[] data, Comparator<Integer> comparator) {
        PriorityQueueCustom<Integer> q = new PriorityQueueCustom<>(comparator);
        for (Integer x : data) {
            q.add(x);
        }
        long sum = 0;
        while (!q.isEmpty()) {
            sum += q.poll();
        }
        sink = sum;
    }

    private static void standardQueue(Integer[] data) {
        PriorityQueue<Integer> q = new PriorityQueue<>();
        for (Integer x : data) {
            q.add(x);
        }
        long sum = 0;
        while (!q.isEmpty()) {
            sum += q.poll();
        }
        sink = sum;
    }

    private static void customMap(Integer[] data) {
        HashMapCustom<Integer, Integer> map = new HashMapCustom<>();
        for (Integer x : data) {
            map.put(x, x);
        }
        long sum = 0;
        for (Integer x : data) {
            sum += map.get(x);
        }
        sink = sum;
    }

    private static void standardMap(Integer[] data) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (Integer x : data) {
            map.put(x, x);
        }
        long sum = 0;
        for (Integer x : data) {
            sum += map.get(x);
        }
        sink = sum;
    }
}
