package ru.aston.hometaskTest.module3;

import org.junit.jupiter.api.Test;
import ru.aston.hometask.module3.adapter.OldBankAPI;
import ru.aston.hometask.module3.adapter.OldBankAPIAdapter;
import ru.aston.hometask.module3.adapter.PayPal;
import ru.aston.hometask.module3.adapter.Payment;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AdapterTest {

    private final Payment payment = new PayPal();

    private final OldBankAPI oldBankAPI = new OldBankAPI();

    private final OldBankAPIAdapter oldBankAPIAdapter = new OldBankAPIAdapter(oldBankAPI);

    @Test
    void testPayPal() {
        assertEquals("Оплата через PayPal", payment.pay());
    }

    @Test
    void testOldBankAPIAdapter() {
        assertEquals("Оплата старым способом", oldBankAPIAdapter.pay());
    }

}
