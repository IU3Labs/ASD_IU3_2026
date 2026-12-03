package ru.bmstu.lab1;

import java.util.Scanner;

/**
 * Задача 28. Медиана массива.
 */
public class Task28 {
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
            mergeSort(arr, new int[n], 0, n);
            if (n % 2 != 0) {
                System.out.println(arr[n / 2]);
            } else {
                double median = ((long) arr[n / 2 - 1] + arr[n / 2]) / 2.0;
                System.out.println(median);
            }
        }
    }
    private static void mergeSort(int[] arr, int[] buffer, int left, int right) {
        if (right - left <= 1) {
            return;
        }
        int middle = left + (right - left) / 2;
        mergeSort(arr, buffer, left, middle);
        mergeSort(arr, buffer, middle, right);
        merge(arr, buffer, left, middle, right);
    }

    private static void merge(int[] arr, int[] buffer, int left, int middle, int right) {
        int i = left;
        int j = middle;
        for (int k = left; k < right; k++) {
            if (i < middle && (j >= right || arr[i] <= arr[j])) {
                buffer[k] = arr[i++];
            } else {
                buffer[k] = arr[j++];
            }
        }
        for (int k = left; k < right; k++) {
            arr[k] = buffer[k];
        }
    }
}
