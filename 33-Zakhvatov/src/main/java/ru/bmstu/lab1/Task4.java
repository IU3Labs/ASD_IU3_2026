package ru.bmstu.lab1;

import java.util.Scanner;

/**
 * Задача 4. Все индексы элемента.
 */
public class Task4 {

    /** Возвращает индексы всех вхождений заданного числа по возрастанию. */
    public static int[] findAll(int[] arr, int x) {
        int cnt = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                cnt++;
            }
        }
        int[] res = new int[cnt];

        int k = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                res[k] = i;
                k++;
            }
        }
        return res;
    }

    /** Читает входные данные и печатает результат. */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = Lab1Console.readArray(input);
        Lab1Console.printArray(findAll(arr, input.nextInt()));
    }
}
