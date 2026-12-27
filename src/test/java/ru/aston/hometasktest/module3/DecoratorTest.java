package ru.aston.hometasktest.module3;

import org.junit.jupiter.api.Test;
import ru.aston.hometask.module3.decorator.BasicCoffee;
import ru.aston.hometask.module3.decorator.Coffee;
import ru.aston.hometask.module3.decorator.Espresso;
import ru.aston.hometask.module3.decorator.Latte;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DecoratorTest {

    Coffee basicCoffee = new BasicCoffee();
    Coffee latte = new Latte(basicCoffee);
    Coffee espresso = new Espresso(basicCoffee);

    @Test
    void basicCoffee_test() {
        assertEquals("Basic coffee", basicCoffee.orderCoffee());
    }

    @Test
    void latteCoffee_test() {
        assertEquals("Basic coffee and Latte.", latte.orderCoffee());
    }

    @Test
    void espressoCoffee_test() {
        assertEquals("Basic coffee and Espresso.", espresso.orderCoffee());
    }

}
