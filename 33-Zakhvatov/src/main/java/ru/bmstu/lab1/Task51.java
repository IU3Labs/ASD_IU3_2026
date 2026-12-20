package ru.bmstu.lab1;

import java.util.Scanner;

/**
 * Задача 51. Максимум в каждой строке матрицы.
 */
public class Task51 {

    /** Возвращает максимум каждой строки матрицы. */
    public static int[] rowMaxes(int[][] matrix) {
        int n = matrix.length;
        int[] res = new int[n];

        for (int i = 0; i < n; i++) {
            int max = matrix[i][0];
            for (int j = 1; j < matrix[i].length; j++) {
                if (matrix[i][j] > max) {
                    max = matrix[i][j];
                }
            }
            res[i] = max;
        }

        return res;
    }

    /** Читает входные данные и печатает результат. */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Lab1Console.printArray(rowMaxes(Lab1Console.readMatrix(input)));
    }
}
