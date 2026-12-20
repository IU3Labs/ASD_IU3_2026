package ru.bmstu.lab1;

import java.util.Scanner;

/**
 * Задача 50. Сумма столбцов матрицы.
 */
public class Task50 {

    /** Возвращает суммы столбцов матрицы слева направо. */
    public static long[] colSums(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        long[] res = new long[m];

        for (int j = 0; j < m; j++) {
            long s = 0;
            for (int i = 0; i < n; i++) {
                s += matrix[i][j];
            }
            res[j] = s;
        }

        return res;
    }

    /** Читает входные данные и печатает результат. */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Lab1Console.printArray(colSums(Lab1Console.readMatrix(input)));
    }
}
