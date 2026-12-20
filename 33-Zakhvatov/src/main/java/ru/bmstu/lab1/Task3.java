package ru.bmstu.lab1;

import java.util.Scanner;

/**
 * Задача 3. Подсчёт вхождений.
 */
public class Task3 {

    /** Подсчитывает вхождения заданного числа. */
    public static int countOccurrences(int[] arr, int x) {
        int k = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                k++;
            }
        }

        return k;
    }

    /** Читает входные данные и печатает результат. */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = Lab1Console.readArray(input);
        System.out.println(countOccurrences(arr, input.nextInt()));
    }
}
