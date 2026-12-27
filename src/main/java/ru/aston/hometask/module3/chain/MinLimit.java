package ru.aston.hometask.module3.chain;

import java.math.BigDecimal;
import java.util.Objects;

public class MinLimit extends ValidateTransaction {
    private static final BigDecimal PIN_THRESHOLD = BigDecimal.valueOf(1000);
    @Override
    public void check(MoneyTransaction moneyTransaction) {
        Objects.requireNonNull(moneyTransaction, "moneyTransaction must not be null");
        if (moneyTransaction.getAmount().compareTo(PIN_THRESHOLD) > 0) {
            System.out.println("Enter PIN");
        }
        checkNext(moneyTransaction);
    }
}
