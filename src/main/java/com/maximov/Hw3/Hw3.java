package com.maximov.Hw3;

import java.util.Scanner;

public class Hw3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        greetings();
        int a = scan.nextInt();
        int b = scan.nextInt();
        int c = scan.nextInt();
        checkSign(a, b, c);
        selectColor(11);
        compareNumbers();
        addOrSubtractAndPrint(10,5,true);


    }

    public static void greetings() {
        System.out.print("Hello\nWorld\nfrom\nJava\n");
    }

    public static void checkSign(int a, int b, int c) {
        if ((a + b + c) > 0) System.out.println("Amount is positive");
        else System.out.println("Amount is negative");
    }

    public static void selectColor(int data) {
        if (data <= 10) System.out.println("Red");
        else if (data <= 20) System.out.println("Yellow"); // if data > 10 it`ll automatically be true
        else System.out.println("Green");

    }

    public static void compareNumbers() {
        int a = 10;
        int b = 20;
        if (a >= b) System.out.println("a >= b");
        else System.out.println("a < b");
    }
    public static void addOrSubtractAndPrint(int initValue, int delta, boolean increment){
        if (increment){
            initValue += delta;
            System.out.println(initValue);
        }
        else{
            initValue -= delta;
            System.out.println(initValue);
        }
    }

}
