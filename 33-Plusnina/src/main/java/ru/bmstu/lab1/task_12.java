
package ru.bmstu.lab1;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Задача 12. Пара с заданной суммой.
 * Вход: массив из n целых чисел и число s.
 * Выход: индексы i < j с минимальным i, затем j,
 * для которых ai + aj = s. Если пары нет — -1 -1.
 * Ожидаемая временная сложность: O(n).
 * Пространственная сложность: O(n).
 */
public final class task_12 {

    /**
     * Находит пару элементов с заданной суммой.
     *
     * @param array исходный массив
     * @param s заданная сумма
     * @return индексы найденной пары или {-1, -1}
     */
    public static int[] findPair(int[] array, int s) {
        Map<Integer, Integer> seen = new HashMap<>();

        int bestI = -1;
        int bestJ = -1;

        for (int j = 0; j < array.length; j++) {
            long complement = (long) s - array[j];

            if (complement >= Integer.MIN_VALUE
                    && complement <= Integer.MAX_VALUE) {

                Integer i = seen.get((int) complement);

                if (i != null && (bestI == -1
                        || i < bestI
                        || (i == bestI && j < bestJ))) {
                    bestI = i;
                    bestJ = j;
                }
            }

            seen.putIfAbsent(array[j], j);
        }

        return new int[]{bestI, bestJ};
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            int s = sc.nextInt();
            int[] res = findPair(a, s);
            System.out.println(res[0] + " " + res[1]);
        }
    }
}
