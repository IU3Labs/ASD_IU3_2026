package ru.bmstu.lab1.task_25;

import java.util.Scanner;

/**
 * Задача 25. Сумма элементов
 * Вход: массив из n целых чисел.
 * Выход: сумма всех элементов.
 */
public class Task25 {

    /**
     * Вычисляет сумму элементов массива.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            return;
        }

        int n = scanner.nextInt();
        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        long sum = 0;

        for (int i = 0; i < n; i++) {
            sum += array[i];
        }

        System.out.println(sum);
        scanner.close();
    }
}
