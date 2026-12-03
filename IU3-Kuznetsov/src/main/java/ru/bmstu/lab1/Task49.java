package ru.bmstu.lab1;

import java.util.Scanner;

/**
 * Задача 49. Суммы строк матрицы.
 */
public class Task49 {
    /**
     * Читает данные из стандартного ввода и выводит результат.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int[][] matrix = new int[n][m];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    matrix[i][j] = sc.nextInt();
                }
            }
            for (int i = 0; i < n; i++) {
                long sum = 0;
                for (int j = 0; j < m; j++) {
                    sum += matrix[i][j];
                }
                if (i != 0) {
                    System.out.print(" ");
                }
                System.out.print(sum);
            }
            System.out.println();
        }
    }
}
