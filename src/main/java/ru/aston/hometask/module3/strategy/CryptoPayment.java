package ru.aston.hometask.module3.strategy;

public class CryptoPayment implements PaymentStrategy {
    @Override
    public String payment() {
        return "Оплачено с помощью криптовалюты";
    }
}
