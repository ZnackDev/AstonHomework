package ru.aston.hometaskTest.module3;

import org.junit.jupiter.api.Test;
import ru.aston.hometask.module3.chainOfResponsibility.MaxLimit;
import ru.aston.hometask.module3.chainOfResponsibility.MinLimit;
import ru.aston.hometask.module3.chainOfResponsibility.MoneyTransaction;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class ChainOfResponsibility {

    private final MinLimit minLimit = new MinLimit();
    private final MaxLimit maxLimit = new MaxLimit();

    @Test
    void shouldExecuteBothValidators() {

        minLimit.setNext(maxLimit);

        MoneyTransaction transaction = new MoneyTransaction(15000);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        minLimit.check(transaction);

        String result = output.toString();

        assertTrue(result.contains("Enter PIN"));
        assertTrue(result.contains("Maximum transaction size exceeded"));
    }

    @Test
    void shouldAskPinButNotRejectTransaction() {

        minLimit.setNext(maxLimit);

        MoneyTransaction transaction = new MoneyTransaction(5000);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        minLimit.check(transaction);

        String result = output.toString();

        assertTrue(result.contains("Enter PIN"));
        assertFalse(result.contains("Maximum transaction size exceeded"));
    }

    @Test
    void shouldNotPrintAnythingWhenAmountIsBelow1000() {

        minLimit.setNext(maxLimit);

        MoneyTransaction transaction = new MoneyTransaction(500);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        minLimit.check(transaction);

        assertEquals("", output.toString());
    }
}
