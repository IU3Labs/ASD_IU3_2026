package ru.bmstu.lab1;

import java.math.BigInteger;
import java.util.Scanner;

/**
 * Задача 27. Сумма квадратов.
 */
public class Task27 {
    /**
     * Читает данные из стандартного ввода и выводит результат.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            BigInteger sum = BigInteger.ZERO;
            for (int i = 0; i < n; i++) {
                long x = sc.nextInt();
                sum = sum.add(BigInteger.valueOf(x * x));
            }
            System.out.println(sum);
        }
    }
}
