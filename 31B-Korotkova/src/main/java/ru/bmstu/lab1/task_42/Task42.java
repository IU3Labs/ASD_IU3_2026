package ru.bmstu.lab1.task_42;

import java.util.Scanner;

/** Задача 42. Вставка в отсортированный массив.
 * Найти позицию бинарным поиском и вставить элемент.
 */
public final class Task42 {
    private Task42() {}

    /** Returns a new sorted array containing the additional value. */
    public static int[] insert(int[] a, int x) {
        int left = 0;
        int right = a.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (a[mid] < x) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        int[] result = new int[a.length + 1];
        System.arraycopy(a, 0, result, 0, left);
        result[left] = x;
        System.arraycopy(a, left, result, left + 1, a.length - left);
        return result;
    }

    /** Reads input and prints the result. */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }
        int[] result = insert(a, in.nextInt());
        for (int i = 0; i < result.length; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(result[i]);
        }
        System.out.println();
    }
}
