package ru.aston.hometask.module3.chainOfResponsibility;

public class MaxLimit extends ValidateTransaction {
    @Override
    public void check(MoneyTransaction moneyTransaction) {
        if (moneyTransaction.getAmount() > 10000) {
            System.out.println("Maximum transaction size exceeded");
        }
    }
}
