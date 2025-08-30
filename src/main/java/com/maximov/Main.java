package com.maximov;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[][] array = new int[][]{{1,2,4},{0,-2,3},{0,0,19}};

        System.out.println(sumOfPositiveElements(array));
        printSquare(13);

    }
    public static int sumOfPositiveElements(int[][] array){
        int sum = 0;
        for(int i = 0; i < array.length; i ++){
            for(int j = 0; j < array[i].length; j ++){
                if(array[i][j] > 0){
                    sum += array[i][j];
                }
            }
        }
        return sum;
    }
    public static void printSquare(int size){
        int[][] array = new int[size][size];
        for(int i = 0; i < array.length; i ++){
            for(int j = 0; j < array[1].length; j ++){
                if(i > 0 && i < size - 1 && j > 0 &&  j < size - 1){
                    System.out.print("   ");
                }
                else{
                    System.out.print(" * ");
                }
            }
            System.out.println();
        }
    }
}