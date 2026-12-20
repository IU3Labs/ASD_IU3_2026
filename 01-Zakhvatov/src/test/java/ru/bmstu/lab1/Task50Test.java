package ru.bmstu.lab1;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Task50Test {

    @Test
    void shouldCalculateColSumsForRegularMatrix() {
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6}
        };
        long[] exp = {5, 7, 9};
        Assertions.assertArrayEquals(exp, Task50.colSums(matrix));
    }

    @Test
    void shouldCalculateColSumsWithNegatives() {
        int[][] matrix = {
            {-2, 10},
            {2, -5}
        };
        long[] exp = {0, 5};
        Assertions.assertArrayEquals(exp, Task50.colSums(matrix));
    }

    @Test
    void shouldCalculateColSumsForSquareMatrix() {
        int[][] matrix = {
            {1, 4},
            {2, 5}
        };
        long[] exp = {3, 9};
        Assertions.assertArrayEquals(exp, Task50.colSums(matrix));
    }

    @Test
    void shouldSumColumnsBeyondIntRange() {
        int[][] matrix = {{Integer.MAX_VALUE}, {Integer.MAX_VALUE}};
        Assertions.assertArrayEquals(new long[]{2L * Integer.MAX_VALUE}, Task50.colSums(matrix));
    }
}
