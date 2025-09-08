package com.pg.sports.reward.designPattern.structural;

public class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String make() {
        return decoratedCoffee.make() + " + sugar";
    }

    @Override
    public double cost() {
        return decoratedCoffee.cost() + 0.5; // Add cost for sugar
    }
}
