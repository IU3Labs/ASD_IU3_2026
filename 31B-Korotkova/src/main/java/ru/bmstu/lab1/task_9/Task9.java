package ru.bmstu.lab1.task_9;

import java.util.Scanner;

/** Задача 9. Проверка отсортированности.
 * Проверить, является ли массив неубывающим.
 */
public final class Task9 {
    private Task9() {}

    /** Returns true when all neighboring elements are ordered. */
    public static boolean sorted(int[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1] > a[i]) {
                return false;
            }
        }
        return true;
    }

    /** Reads input and prints the result. */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }
        System.out.println(sorted(a) ? "YES" : "NO");
    }
}
