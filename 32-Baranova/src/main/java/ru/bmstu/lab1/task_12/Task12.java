package ru.bmstu.lab1.task_12;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Задача 12. Пара с заданной суммой.
 * Вход: массив из n целых чисел и число s.
 * Выход: индексы первой подходящей пары или -1 -1.
 */
public class Task12 {

    /**
     * Находит пару с заданной суммой и минимальными индексами.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            return;
        }

        int n = scanner.nextInt();
        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        if (!scanner.hasNextInt()) {
            return;
        }

        int s = scanner.nextInt();

        Map<Long, Integer> indices = new HashMap<>();

        int bestI = -1;
        int bestJ = -1;

        // При обходе справа налево сохраняется пара с наименьшим первым индексом.
        for (int i = n - 1; i >= 0; i--) {
            long needed = (long) s - array[i];
            Integer j = indices.get(needed);

            if (j != null) {
                bestI = i;
                bestJ = j;
            }

            indices.put((long) array[i], i);
        }

        System.out.println(bestI + " " + bestJ);
        scanner.close();
    }
}
