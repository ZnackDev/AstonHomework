package ru.aston.hometasktest.module3;

import org.junit.jupiter.api.Test;
import ru.aston.hometask.module3.chain.MaxLimit;
import ru.aston.hometask.module3.chain.MinLimit;
import ru.aston.hometask.module3.chain.MoneyTransaction;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

public class ChainOfResponsibility {

    private final MinLimit minLimit = new MinLimit();
    private final MaxLimit maxLimit = new MaxLimit();

    @Test
    void should_execute_both_validators() {
        minLimit.setNext(maxLimit);
        MoneyTransaction transaction = new MoneyTransaction(15000);

        String result = captureOutput(() -> minLimit.check(transaction));

        assertTrue(result.contains("Enter PIN"));
        assertTrue(result.contains("Maximum transaction size exceeded"));
    }

    @Test
    void should_askPin_but_NotRejectTransaction() {
        minLimit.setNext(maxLimit);
        MoneyTransaction transaction = new MoneyTransaction(5000);

        String result = captureOutput(() -> minLimit.check(transaction));

        assertTrue(result.contains("Enter PIN"));
        assertFalse(result.contains("Maximum transaction size exceeded"));
    }

    @Test
    void should_notPrintAnything_whenAmount_isBelow1000() {
        minLimit.setNext(maxLimit);
        MoneyTransaction transaction = new MoneyTransaction(500);

        String result = captureOutput(() -> minLimit.check(transaction));

        assertEquals("", result);
    }

    private String captureOutput(Runnable action) {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (PrintStream tempOut = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(tempOut);
            action.run();
        } finally {
            System.setOut(originalOut);
        }
        return output.toString(StandardCharsets.UTF_8);
    }
}
