package ru.bmstu.lab1;

import java.util.Scanner;

/**
 * Задача 13. Сортировка выбором.
 */
public class Task13 {

    /** Сортирует исходный массив выбором по неубыванию. */
    public static int[] selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            int tmp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = tmp;
        }
        return arr;
    }

    /** Читает входные данные и печатает результат. */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Lab1Console.printArray(selectionSort(Lab1Console.readArray(input)));
    }
}
