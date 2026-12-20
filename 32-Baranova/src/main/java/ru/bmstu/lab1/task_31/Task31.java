package ru.bmstu.lab1.task_31;

import java.math.BigInteger;
import java.util.Scanner;

/**
 * Задача 31. Скалярное произведение
 * Вход: два массива одинаковой длины n.
 * Выход: скалярное произведение (сумма попарных произведений).
 */
public class Task31 {

    /**
     * Вычисляет и выводит скалярное произведение двух массивов.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            return;
        }

        int n = scanner.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
        }

        for (int i = 0; i < n; i++) {
            b[i] = scanner.nextInt();
        }

        BigInteger scalarProduct = BigInteger.ZERO;

        for (int i = 0; i < n; i++) {
            long product = (long) a[i] * b[i];
            scalarProduct = scalarProduct.add(BigInteger.valueOf(product));
        }

        System.out.println(scalarProduct);
        scanner.close();
    }
}
