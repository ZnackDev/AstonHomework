package ru.aston.hometask.module3.decorator;

public class Espresso extends CoffeeDecorator {
    public Espresso(Coffee decoratedCoffee) {
        super(decoratedCoffee);
    }

    @Override
    public String orderCoffee() {
        return super.orderCoffee() + " and Espresso.";
    }
}
