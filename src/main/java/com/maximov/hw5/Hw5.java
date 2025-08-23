package com.maximov.hw5;

import java.util.Arrays;

public class Hw5 {
    public static void main(String[] args) {
        printString(5, "Lesson");
        int[] array = new int[]{60, 2, 33, 107, 267, 43, 11, 9, 1, 99};
        int[] arrayCopyForEnlardingArrayElement = Arrays.copyOf(array, array.length);
        int[] arrayCopyForPrintSumOfHalfArray = Arrays.copyOf(array, array.length);
        arrayInputAndPrint(array);
        fillArrayToNumber(5, array);
        enlardingArrayElement(10, arrayCopyForEnlardingArrayElement);
        printSumOfHalfArray(arrayCopyForPrintSumOfHalfArray);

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
    public static void fillArrayToNumber(int number,int[] array){
        Arrays.fill(array, number);
        System.out.println(Arrays.toString(array));
    }
    public static void enlardingArrayElement(int number, int[] array){
        for(int i = 0; i < array.length; i ++){
            array[i] += number;
        }
        System.out.println(Arrays.toString(array));
    }
    public static void printSumOfHalfArray(int[] array){
        int[] arrCopyFirstHalf = Arrays.copyOfRange(array, 0, array.length / 2);
        int[] arrCopySecondHalf = Arrays.copyOfRange(array, array.length / 2, array.length);
        if(Arrays.stream(arrCopyFirstHalf).sum() > Arrays.stream(arrCopySecondHalf).sum()){
            System.out.println(Arrays.stream(arrCopyFirstHalf).sum());
        }
        else{
            System.out.println(Arrays.stream(arrCopySecondHalf).sum());
        }

    }
}

