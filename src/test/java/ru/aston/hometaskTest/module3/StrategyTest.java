package ru.aston.hometaskTest.module3;

import org.junit.jupiter.api.Test;
import ru.aston.hometask.module3.strategy.CardPayment;
import ru.aston.hometask.module3.strategy.CashPayment;
import ru.aston.hometask.module3.strategy.CryptoPayment;
import ru.aston.hometask.module3.strategy.Customer;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StrategyTest {

    private final CardPayment cardPayment = new CardPayment();
    private final CashPayment cashPayment = new CashPayment();
    private final CryptoPayment cryptoPayment = new CryptoPayment();

    private Customer testCustomer = new Customer(cardPayment);

    @Test
    void mustReturnTheCardPaymentMethod() {

        String result = testCustomer.payment();

        assertEquals("Оплачено с помощью банковской карты", result);
    }

    @Test
    void mustReturnTheCashPaymentMethod() {
        testCustomer.setPaymentStrategy(cashPayment);

        String result = testCustomer.payment();

        assertEquals("Оплачено с помощью наличных", result);
    }

    @Test
    void mustReturnTheCryptoPaymentMethod() {
        testCustomer.setPaymentStrategy(cryptoPayment);

        String result = testCustomer.payment();

        assertEquals("Оплачено с помощью криптовалюты", result);
    }

}
