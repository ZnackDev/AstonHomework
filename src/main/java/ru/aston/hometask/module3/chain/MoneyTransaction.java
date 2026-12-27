package ru.aston.hometask.module3.chain;

import java.math.BigDecimal;
import java.util.Objects;

public class MoneyTransaction {

    private final BigDecimal amount;

    public MoneyTransaction(double amount) {
        this.amount = Objects.requireNonNull(BigDecimal.valueOf(amount), "amount must not be null");
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
