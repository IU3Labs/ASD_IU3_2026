package ru.bmstu.lab1;

import java.util.Scanner;

/**
 * Задача 15. Пузырьковая сортировка с подсчётом обменов.
 */
public class Task15 {

    /** Отсортированный массив и число обменов. */
    public record Result(int[] sortedArray, long swapCount) {
    }

    /** Сортирует исходный массив по неубыванию и подсчитывает обмены. */
    public static Result bubbleSort(int[] arr) {
        long k = 0;
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int tmp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tmp;
                    k++;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }

        return new Result(arr, k);
    }

    /** Читает входные данные и печатает результат. */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Result result = bubbleSort(Lab1Console.readArray(input));
        Lab1Console.printArray(result.sortedArray());
        System.out.println(result.swapCount());
    }
}
