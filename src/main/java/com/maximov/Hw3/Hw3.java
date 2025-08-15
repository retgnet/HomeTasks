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


    }

    public static void greetings() {
        System.out.print("Hello\nWorld\nfrom\nJava\n");
    }
    public static void checkSign(int a, int b, int c){
        if((a + b + c) > 0) System.out.println("Amount is positive");
        else System.out.println("Amount is negative");
    }

    public static void selectColor(int data) {
        if(data <= 10) System.out.println("Red");
        else if (data <= 20) System.out.println("Yellow"); // if data > 10 it`ll automatically be true
        else System.out.println("Green");

    }
}
