package ru.aston.hometask.module3.decorator;

public abstract class CoffeDecorator implements Coffe {

    protected Coffe decoratedCoffe;

    public CoffeDecorator(Coffe decoratedCoffe) {
        this.decoratedCoffe = decoratedCoffe;
    }

    @Override
    public String orderCoffee() {
        return decoratedCoffe.orderCoffee();
    }
}
