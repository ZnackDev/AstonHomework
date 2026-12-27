package ru.aston.hometask.module3.decorator;

public abstract class CoffeeDecorator implements Coffee {

    protected Coffee decoratedCoffee;

    public CoffeeDecorator(Coffee decoratedCoffee) {
        this.decoratedCoffee = decoratedCoffee;
    }

    @Override
    public String orderCoffee() {
        return decoratedCoffee.orderCoffee();
    }
}
