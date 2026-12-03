package ru.bmstu.lab1;

import java.util.Scanner;

/**
 * Задача 8. Фильтрация по знаку.
 */
public class Task8 {
    /**
     * Читает данные из стандартного ввода и выводит результат.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            int[] counts = countSigns(arr);
            int[] pos = new int[counts[0]];
            int[] neg = new int[counts[1]];
            fillArrays(arr, pos, neg);
            printArray(pos);
            printArray(neg);
        }
    }

    private static int[] countSigns(int[] arr) {
        int posCount = 0;
        int negCount = 0;
        for (int value : arr) {
            if (value > 0) {
                posCount++;
            } else if (value < 0) {
                negCount++;
            }
        }
        return new int[]{posCount, negCount};
    }

    private static void fillArrays(int[] arr, int[] pos, int[] neg) {
        int p = 0;
        int ng = 0;
        for (int value : arr) {
            if (value > 0) {
                pos[p++] = value;
            } else if (value < 0) {
                neg[ng++] = value;
            }
        }
    }

    private static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (i != 0) {
                System.out.print(" ");
            }
            System.out.print(arr[i]);
        }
        System.out.println();
    }
}
