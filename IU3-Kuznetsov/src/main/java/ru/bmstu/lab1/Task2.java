package ru.bmstu.lab1;

import java.util.Scanner;

/**
 * Задача 2. Индекс первого вхождения.
 */
public class Task2 {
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
            int target = sc.nextInt();
            int result = -1;
            for (int i = 0; i < n; i++) {
                if (arr[i] == target) {
                    result = i;
                    break;
                }
            }
            System.out.println(result);
        }
    }
}
