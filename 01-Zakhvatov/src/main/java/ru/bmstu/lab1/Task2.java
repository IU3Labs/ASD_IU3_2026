package ru.bmstu.lab1;

import java.util.Scanner;

/**
 * Задача 2. Индекс первого вхождения.
 */
public class Task2 {

    public static int findFirst(int[] arr, int x) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) return i;
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = Lab1Console.readArray(input);
        System.out.println(findFirst(arr, input.nextInt()));
    }
}
