package ru.bmstu.lab1;

import java.util.Scanner;

/**
 * Задача 5. Сумма элементов на чётных позициях.
 */
public class Task5 {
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
            long sum = 0;
            for (int i = 0; i < n; i += 2) {
                sum += arr[i];
            }
            System.out.println(sum);
        }
    }
}
