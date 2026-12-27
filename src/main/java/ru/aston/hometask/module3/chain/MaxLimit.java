package ru.aston.hometask.module3.chain;

import java.math.BigDecimal;
import java.util.Objects;

public class MaxLimit extends ValidateTransaction {
    private static final BigDecimal MAX_AMOUNT = BigDecimal.valueOf(10000);

    @Override
    public void check(MoneyTransaction moneyTransaction) {
        Objects.requireNonNull(moneyTransaction, "moneyTransaction must not be null");
        if (moneyTransaction.getAmount().compareTo(MAX_AMOUNT) > 0) {
            System.out.println("Maximum transaction size exceeded");
        }
    }
}
