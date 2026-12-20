package ru.bmstu.lab1;

import java.util.Scanner;

/**
 * Задача 1. Максимум и минимум.
 */
public class Task1 {

    /** Возвращает минимум и максимум массива в этом порядке. */
    public static int[] findMinMax(int[] arr) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return new int[]{min, max};
    }

    /** Читает входные данные и печатает результат. */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Lab1Console.printArray(findMinMax(Lab1Console.readArray(input)));
    }
}
