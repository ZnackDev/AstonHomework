package ru.aston.hometask.module3.decorator;

public class Espresso extends CoffeDecorator {
    public Espresso(Coffe decoratedCoffe) {
        super(decoratedCoffe);
    }

    @Override
    public String orderCoffee() {
        return super.orderCoffee() + " and Espresso.";
    }
}
