package ru.bmstu.lab1;

import java.util.Scanner;

/**
 * Задача 49. Сумма строк матрицы.
 */
public class Task49 {

    /** Возвращает суммы строк матрицы в исходном порядке. */
    public static long[] rowSums(int[][] matrix) {
        int n = matrix.length;
        long[] res = new long[n];

        for (int i = 0; i < n; i++) {
            long s = 0;
            for (int j = 0; j < matrix[i].length; j++) {
                s += matrix[i][j];
            }
            res[i] = s;
        }

        return res;
    }

    /** Читает входные данные и печатает результат. */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Lab1Console.printArray(rowSums(Lab1Console.readMatrix(input)));
    }
}
