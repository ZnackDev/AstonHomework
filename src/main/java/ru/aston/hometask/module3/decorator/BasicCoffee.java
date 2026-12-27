package ru.aston.hometask.module3.decorator;

public class BasicCoffee implements Coffee {
    @Override
    public String orderCoffee() {
        return "Basic coffee";
    }
}
