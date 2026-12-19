package ru.bmstu.lab1.task_19;

import java.util.Scanner;

/** Задача 19. Слияние двух отсортированных массивов.
 * Слить два неубывающих массива за O(n+m).
 */
public final class Task19 {
    private Task19() {}

    /** Merges arrays while preserving all duplicates. */
    public static int[] merge(int[] a, int[] b) {
        int[] result = new int[a.length + b.length];
        int i = 0;
        int j = 0;
        for (int k = 0; k < result.length; k++) {
            if (j == b.length || (i < a.length && a[i] <= b[j])) {
                result[k] = a[i++];
            } else {
                result[k] = b[j++];
            }
        }
        return result;
    }

    /** Reads input and prints the result. */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        int[] a = new int[n];
        int[] b = new int[m];
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }
        for (int i = 0; i < m; i++) {
            b[i] = in.nextInt();
        }
        int[] result = merge(a, b);
        for (int i = 0; i < result.length; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(result[i]);
        }
        System.out.println();
    }
}
