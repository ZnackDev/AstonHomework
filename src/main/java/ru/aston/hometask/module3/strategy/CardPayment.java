package ru.aston.hometask.module3.strategy;

public class CardPayment implements PaymentStrategy {
    @Override
    public String payment() {
        return "Оплачено с помощью банковской карты";
    }
}
