package ru.bmstu.lab1.task_57;

import java.util.Scanner;

/** Задача 57. Спиральный обход матрицы.
 * Обойти прямоугольную матрицу по часовой стрелке.
 */
public final class Task57 {
    private Task57() {}

    /** Returns the clockwise spiral starting at the upper-left corner. */
    public static int[] spiral(int[][] a) {
        if (a.length == 0 || a[0].length == 0) {
            return new int[0];
        }
        int top = 0;
        int bottom = a.length - 1;
        int left = 0;
        int right = a[0].length - 1;
        int[] result = new int[a.length * a[0].length];
        int k = 0;
        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) {
                result[k++] = a[top][j];
            }
            top++;
            for (int i = top; i <= bottom; i++) {
                result[k++] = a[i][right];
            }
            right--;
            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    result[k++] = a[bottom][j];
                }
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result[k++] = a[i][left];
                }
                left++;
            }
        }
        return result;
    }

    /** Reads input and prints the result. */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        int[][] a = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                a[i][j] = in.nextInt();
            }
        }
        int[] result = spiral(a);
        for (int i = 0; i < result.length; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(result[i]);
        }
        System.out.println();
    }
}
