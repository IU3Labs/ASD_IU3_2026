package ru.bmstu.lab1;

import java.util.Scanner;

/**
 * Задача 9. Проверка отсортированности.
 */
public class Task9 {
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
            boolean isSorted = true;
            for (int i = 1; i < n; i++) {
                if (arr[i] < arr[i - 1]) {
                    isSorted = false;
                    break;
                }
            }
            System.out.println(isSorted ? "YES" : "NO");
        }
    }
}
