package com.pg.sports.reward.designPattern.structural;

public class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String make() {
        return decoratedCoffee.make() + " + milk";
    }

    @Override
    public double cost() {
        return decoratedCoffee.cost() + 1.5; // Add cost for milk
    }
}


 