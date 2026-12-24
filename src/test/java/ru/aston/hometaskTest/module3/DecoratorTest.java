package ru.aston.hometaskTest.module3;

import org.junit.jupiter.api.Test;
import ru.aston.hometask.module3.decorator.BasicCoffe;
import ru.aston.hometask.module3.decorator.Coffe;
import ru.aston.hometask.module3.decorator.Espresso;
import ru.aston.hometask.module3.decorator.Latte;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DecoratorTest {

    Coffe basicCoffe = new BasicCoffe();
    Coffe latte = new Latte(basicCoffe);
    Coffe espresso = new Espresso(basicCoffe);

    @Test
    void basicCoffeeTest() {
        assertEquals("Basic coffee", basicCoffe.orderCoffee());
    }

    @Test
    void latteCoffeeTest() {
        assertEquals("Basic coffee and Latte.", latte.orderCoffee());
    }

    @Test
    void espressoCoffeeTest() {
        assertEquals("Basic coffee and Espresso.", espresso.orderCoffee());
    }

}
