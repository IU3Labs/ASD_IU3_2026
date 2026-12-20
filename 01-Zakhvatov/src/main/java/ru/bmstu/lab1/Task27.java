package ru.bmstu.lab1;

import java.math.BigInteger;
import java.util.Scanner;

/**
 * Задача 27. Сумма квадратов элементов массива.
 */
public class Task27 {

    public static BigInteger sumOfSquares(int[] arr) {
        BigInteger s = BigInteger.ZERO;
        for (int i = 0; i < arr.length; i++) {
            long square = (long) arr[i] * arr[i];
            s = s.add(BigInteger.valueOf(square));
        }
        return s;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(sumOfSquares(Lab1Console.readArray(input)));
    }
}
