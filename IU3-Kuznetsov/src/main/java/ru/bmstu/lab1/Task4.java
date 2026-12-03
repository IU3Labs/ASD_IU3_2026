package ru.bmstu.lab1;

import java.util.Scanner;

/**
 * Задача 4. Все индексы элемента.
 */
public class Task4 {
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
            boolean first = true;
            for (int i = 0; i < n; i++) {
                if (arr[i] == target) {
                    if (!first) {
                        System.out.print(" ");
                    }
                    System.out.print(i);
                    first = false;
                }
            }
            System.out.println();
        }
    }
}
