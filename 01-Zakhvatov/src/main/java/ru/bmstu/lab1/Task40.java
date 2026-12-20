package ru.bmstu.lab1;

import java.util.Scanner;

/**
 * Задача 40. Удаление дубликатов из отсортированного массива.
 */
public class Task40 {

    public static int removeDuplicates(int[] arr) {
        if (arr.length == 0) {
            return 0;
        }

        int k = 1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[k - 1]) {
                arr[k] = arr[i];
                k++;
            }
        }

        return k;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = Lab1Console.readArray(input);
        Lab1Console.printArray(arr, removeDuplicates(arr));
    }
}
