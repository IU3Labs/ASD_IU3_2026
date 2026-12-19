package ru.bmstu.lab1.task_39;

import java.util.Scanner;

/** Задача 39. Циклический сдвиг вправо.
 * Сдвинуть массив на k позиций, учитывая k > n.
 */
public final class Task39 {
    private Task39() {}

    /** Rotates the array in place using three reversals. */
    public static void rotate(int[] a, int k) {
        if (a.length == 0) {
            return;
        }
        int shift = Math.floorMod(k, a.length);
        reverse(a, 0, a.length - 1);
        reverse(a, 0, shift - 1);
        reverse(a, shift, a.length - 1);
    }

    private static void reverse(int[] a, int left, int right) {
        while (left < right) {
            int value = a[left];
            a[left++] = a[right];
            a[right--] = value;
        }
    }

    /** Reads input and prints the result. */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }
        rotate(a, in.nextInt());
        int[] result = a;
        for (int i = 0; i < result.length; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(result[i]);
        }
        System.out.println();
    }
}
