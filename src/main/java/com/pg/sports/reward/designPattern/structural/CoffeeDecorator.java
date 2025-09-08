package com.pg.sports.reward.designPattern.structural;

public abstract class CoffeeDecorator implements Coffee {
    protected Coffee decoratedCoffee;

    public CoffeeDecorator(Coffee coffee) {
        this.decoratedCoffee = coffee;
    }

    public String make() {
        return decoratedCoffee.make();
    }

    public double cost() {
        return decoratedCoffee.cost();
    }
}
