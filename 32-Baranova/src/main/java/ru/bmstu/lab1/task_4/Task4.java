package ru.bmstu.lab1.task_4;

import java.util.Scanner;

/**
 * Задача 4. Все индексы элемента
 * Вход: массив из n целых чисел и число x.
 * Выход: все индексы элементов, равных x, в порядке возрастания.
 */
public class Task4 {

    /**
     * Выводит индексы всех вхождений заданного числа.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            return;
        }

        int n = scanner.nextInt();
        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        if (!scanner.hasNextInt()) {
            return;
        }
        int x = scanner.nextInt();

        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (array[i] == x) {
                if (found) {
                    System.out.print(" ");
                }
                System.out.print(i);
                found = true;
            }
        }

        System.out.println();
        scanner.close();
    }
}
