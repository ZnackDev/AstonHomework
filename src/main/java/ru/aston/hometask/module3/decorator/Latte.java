package ru.aston.hometask.module3.decorator;

public class Latte extends CoffeDecorator {

    public Latte(Coffe decoratedCoffe) {
        super(decoratedCoffe);
    }

    @Override
    public String orderCoffee() {
        return super.orderCoffee() + " and Latte.";
    }
}
