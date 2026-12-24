package ru.aston.hometask.module3.chainOfResponsibility;

public class MinLimit extends ValidateTransaction {
    @Override
    public void check(MoneyTransaction moneyTransaction) {
        if (moneyTransaction.getAmount() > 1000) {
            System.out.println("Enter PIN");
        }
        checkNext(moneyTransaction);
    }
}
