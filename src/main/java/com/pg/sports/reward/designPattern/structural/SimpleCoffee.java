package com.pg.sports.reward.designPattern.structural;

public class SimpleCoffee implements Coffee {
    @Override
    public String make() {
        return "Simple coffee";
    }

    @Override
    public double cost() {
        return 5.0; // Base cost
    }
}
 