package com.maximov.hw11;

import lombok.Getter;
import lombok.Setter;

public class Animal {
    @Getter
    @Setter
    private String name;
    @Getter
    @Setter
    private double runningSpeed;
    @Getter
    @Setter
    private double swimmingSpeed;
    @Getter
    @Setter
    private int stamina;
    @Getter
    @Setter
    private boolean isTired;

    public Animal(String name, int stamina, double runningSpeed, double swimmingSpeed) {
        this.name = name;
        this.stamina = stamina;
        this.runningSpeed = runningSpeed;
        this.swimmingSpeed = swimmingSpeed;
        this.isTired = false;
    }


}
