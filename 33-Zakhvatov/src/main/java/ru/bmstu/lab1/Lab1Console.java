package ru.bmstu.lab1;

import java.util.Scanner;

final class Lab1Console {

    private Lab1Console() {
    }

    static int[] readArray(Scanner input) {
        return readValues(input, input.nextInt());
    }

    static int[][] readMatrix(Scanner input) {
        int rows = input.nextInt();
        int columns = input.nextInt();
        int[][] matrix = new int[rows][];
        for (int i = 0; i < rows; i++) {
            matrix[i] = readValues(input, columns);
        }
        return matrix;
    }

    private static int[] readValues(Scanner input, int length) {
        int[] values = new int[length];
        for (int i = 0; i < length; i++) {
            values[i] = input.nextInt();
        }
        return values;
    }

    static void printArray(int[] values) {
        printArray(values, values.length);
    }

    static void printArray(int[] values, int length) {
        for (int i = 0; i < length; i++) {
            if (i > 0) {
                System.out.print(' ');
            }
            System.out.print(values[i]);
        }
        System.out.println();
    }

    static void printArray(long[] values) {
        for (int i = 0; i < values.length; i++) {
            if (i > 0) {
                System.out.print(' ');
            }
            System.out.print(values[i]);
        }
        System.out.println();
    }
}
