package ru.bmstu.lab1.task_34;

import java.util.Scanner;

/** Задача 34. Максимальная сумма подмассива.
 * Алгоритм Кадане: максимальная сумма непустого непрерывного подмассива.
 */
public final class Task34 {
    private Task34() {}

    /** Calculates a maximum nonempty subarray sum using Kadane's algorithm. */
    public static long maxSum(int[] a) {
        long ending = a[0];
        long best = ending;
        for (int i = 1; i < a.length; i++) {
            ending = Math.max(a[i], ending + a[i]);
            best = Math.max(best, ending);
        }
        return best;
    }

    /** Reads input and prints the result. */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }
        System.out.println(maxSum(a));
    }
}
