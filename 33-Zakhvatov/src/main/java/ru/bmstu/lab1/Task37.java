package ru.bmstu.lab1;

import java.util.Scanner;

/**
 * Задача 37. Разворот массива.
 */
public class Task37 {

    /** Разворачивает исходный массив на месте. */
    public static int[] reverse(int[] arr) {
        int l = 0;
        int r = arr.length - 1;

        while (l < r) {
            int tmp = arr[l];
            arr[l] = arr[r];
            arr[r] = tmp;
            l++;
            r--;
        }

        return arr;
    }

    /** Читает входные данные и печатает результат. */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Lab1Console.printArray(reverse(Lab1Console.readArray(input)));
    }
}
