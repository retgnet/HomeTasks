package com.maximov.hw5;

public class Hw5 {
    public static void main(String[] args) {
        printString(5, "Lesson");
        int[] array = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9};
        arrayInputAndPrint(array);
    }

    public static void printString(int number, String str) {
        for (int i = 0; i <= number; i++) {
            System.out.println(str);
        }
    }

    public static void arrayInputAndPrint(int[] array) {
        int sum = 0;
        for (int number : array) {

            if (number >= 5) sum += number;
        }
        System.out.println(sum);
    }
}

