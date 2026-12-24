package ru.aston.hometask.module3.chainOfResponsibility;

public class MoneyTransaction {

    private double amount;

    public MoneyTransaction(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }
}
