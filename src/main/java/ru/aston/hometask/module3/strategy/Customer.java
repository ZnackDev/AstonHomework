package ru.aston.hometask.module3.strategy;

public class Customer {

    private PaymentStrategy paymentStrategy;

    public Customer(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public String payment() {
        return paymentStrategy.payment();
    }
}
