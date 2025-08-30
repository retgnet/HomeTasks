package com.maximov;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[][] array = new int[][]{{1, 2, 4}, {0, -2, 3}, {30, 0, 19}};
        int[][] arrayForZeroingDiagonalArray = new int[][]{{1, 2, 3, 4}, {1, 2, 3, 4}, {1, 2, 3, 4}, {1, 2, 3, 4}};
        int[][] arrayForSumOfSecondLineOfArray = new int[][]{{1, 1, 1}, {100, 200, 300}};

        System.out.println(sumOfPositiveElements(array));
        printSquare(13);
        System.out.println(Arrays.deepToString(zeroingDiagonalArray(arrayForZeroingDiagonalArray)));
        System.out.println(findMax(array));
        System.out.println(sumOfSecondLineOfArray(arrayForSumOfSecondLineOfArray));

    }

    public static int sumOfPositiveElements(int[][] array) {
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] > 0) {
                    sum += array[i][j];
                }
            }
        }
        return sum;
    }

    public static void printSquare(int size) {
        int[][] array = new int[size][size];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[1].length; j++) {
                if (i > 0 && i < size - 1 && j > 0 && j < size - 1) {
                    System.out.print("   ");
                } else {
                    System.out.print(" * ");
                }
            }
            System.out.println();
        }
    }

    public static int[][] zeroingDiagonalArray(int[][] array) {
        int[][] arrayCopy = Arrays.copyOf(array, array.length);
        for (int i = 0; i < array.length; ) {
            for (int j = 0; j < array[1].length; j++) {
                arrayCopy[i][j] = 0;
                i++;
            }


        }
        for (int i = array.length - 1; i >= 0; i--) {
            for (int j = 0; j < array[1].length; j++) {
                arrayCopy[i][j] = 0;
                i--;
            }
        }

        return arrayCopy;
    }

    public static int findMax(int[][] array) {
        int maxElementInArray = 0;

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[1].length; j++) {
                if (array[i][j] > maxElementInArray) {
                    maxElementInArray = array[i][j];
                }
            }
        }
        return maxElementInArray;
    }

    public static int sumOfSecondLineOfArray(int[][] array) {
        int sumOfSecondLine = 0;
        if (array == null || array.length <= 1) {
            return -1;
        }
        int[] secondRow = array[1];
        for (int num : secondRow) {
            sumOfSecondLine += num;
        }
        return sumOfSecondLine;
    }

}