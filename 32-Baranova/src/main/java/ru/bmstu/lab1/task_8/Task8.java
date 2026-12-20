package ru.bmstu.lab1.task_8;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Задача 8. Фильтрация по знаку
 * Вход: массив из n целых чисел.
 * Выход: два массива с положительными и отрицательными элементами.
 * Нули не включаются, порядок элементов сохраняется.
 */
public class Task8 {

    /**
     * Разделяет числа по знаку, сохраняя исходный порядок.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            return;
        }

        int n = scanner.nextInt();
        List<Integer> positives = new ArrayList<>();
        List<Integer> negatives = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int value = scanner.nextInt();
            if (value > 0) {
                positives.add(value);
            } else if (value < 0) {
                negatives.add(value);
            }
        }

        printValues(positives);
        printValues(negatives);
        scanner.close();
    }

    private static void printValues(List<Integer> values) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) {
                result.append(" ");
            }
            result.append(values.get(i));
        }
        System.out.println(result);
    }
}
