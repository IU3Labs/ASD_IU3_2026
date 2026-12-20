package ru.bmstu.lab1.task_26;

import java.util.Scanner;

/**
 * Задача 26. Произведение элементов
 * Вход: массив из n целых чисел.
 * Выход: произведение всех элементов по модулю 10^9 + 7.
 */
public class Task26 {

    private static final long MOD = 1_000_000_007L;

    /**
     * Вычисляет произведение элементов по заданному модулю.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            return;
        }

        int n = scanner.nextInt();
        long[] array = new long[n];

        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextLong();
        }

        long product = 1;

        for (int i = 0; i < n; i++) {
            long val = (array[i] % MOD + MOD) % MOD;
            product = (product * val) % MOD;
        }

        System.out.println(product);
        scanner.close();
    }
}
