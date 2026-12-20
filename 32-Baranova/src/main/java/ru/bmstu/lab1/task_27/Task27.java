package ru.bmstu.lab1.task_27;

import java.math.BigInteger;
import java.util.Scanner;

/**
 * Задача 27. Сумма квадратов
 * Вход: массив из n целых чисел.
 * Выход: сумма квадратов всех элементов.
 */
public class Task27 {

    /**
     * Вычисляет и выводит сумму квадратов элементов массива.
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

        BigInteger sumOfSquares = BigInteger.ZERO;

        for (int i = 0; i < n; i++) {
            long val = array[i];
            sumOfSquares = sumOfSquares.add(BigInteger.valueOf(val * val));
        }

        System.out.println(sumOfSquares);
        scanner.close();
    }
}
