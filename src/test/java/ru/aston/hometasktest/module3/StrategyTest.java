package ru.aston.hometasktest.module3;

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

    private final Customer testCustomer = new Customer(cardPayment);

    @Test
    void must_returnTheCard_paymentMethod() {

        String result = testCustomer.payment();

        assertEquals("Оплачено с помощью банковской карты", result);
    }

    @Test
    void must_returnTheCash_paymentMethod() {
        testCustomer.setPaymentStrategy(cashPayment);

        String result = testCustomer.payment();

        assertEquals("Оплачено с помощью наличных", result);
    }

    @Test
    void must_returnTheCrypto_paymentMethod() {
        testCustomer.setPaymentStrategy(cryptoPayment);

        String result = testCustomer.payment();

        assertEquals("Оплачено с помощью криптовалюты", result);
    }

}
