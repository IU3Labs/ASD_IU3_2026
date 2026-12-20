package ru.bmstu.lab1;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Задача 28. Медиана массива.
 */
public class Task28 {

    /** Вычисляет медиану непустого массива, сохраняя исходный порядок элементов. */
    public static double findMedian(int[] arr) {
        int n = arr.length;
        int[] a = arr.clone();

        Arrays.sort(a);

        if (n % 2 != 0) {
            return (double) a[n / 2];
        } else {
            return ((long) a[n / 2 - 1] + a[n / 2]) / 2.0;
        }
    }

    /** Читает входные данные и печатает результат. */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(findMedian(Lab1Console.readArray(input)));
    }
}
