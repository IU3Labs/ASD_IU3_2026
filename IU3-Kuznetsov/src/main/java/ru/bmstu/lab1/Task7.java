package ru.bmstu.lab1;

import java.util.Scanner;

/**
 * Задача 7. Второй максимум.
 */
public class Task7 {
    /**
     * Читает данные из стандартного ввода и выводит результат.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            int max = arr[0];
            for (int i = 1; i < n; i++) {
                if (arr[i] > max) {
                    max = arr[i];
                }
            }
            int secondMax = Integer.MIN_VALUE;
            for (int value : arr) {
                if (value < max && value > secondMax) {
                    secondMax = value;
                }
            }
            System.out.println(secondMax);
        }
    }
}
