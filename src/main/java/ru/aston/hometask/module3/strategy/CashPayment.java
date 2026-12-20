package ru.aston.hometask.module3.strategy;

public class CashPayment implements PaymentStrategy {

    @Override
    public String payment() {
        return "Оплачено с помощью наличных";
    }

}
