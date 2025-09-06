package com.maximov;

import com.maximov.user.User;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        User user = new User("Максимов", "Николай", "Андреевич", 2003, "Maximov13kola@gmail.com");
        System.out.println(user.toString());


    }

}