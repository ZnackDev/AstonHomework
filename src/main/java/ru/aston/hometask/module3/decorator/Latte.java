package ru.aston.hometask.module3.decorator;

public class Latte extends CoffeeDecorator {

    public Latte(Coffee decoratedCoffee) {
        super(decoratedCoffee);
    }

    @Override
    public String orderCoffee() {
        return super.orderCoffee() + " and Latte.";
    }
}
