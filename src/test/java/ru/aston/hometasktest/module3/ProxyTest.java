package ru.aston.hometasktest.module3;

import org.junit.jupiter.api.Test;
import ru.aston.hometask.module3.proxy.Library;
import ru.aston.hometask.module3.proxy.ProxyLibrary;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProxyTest {
    private final Library libUser = new ProxyLibrary("user");
    private final Library libAdmin = new ProxyLibrary("admin");

    @Test
    void lib_userAccess_test() {
        assertEquals("Access denied!", libUser.accessBook("BookA"));
    }

    @Test
    void lib_adminAccess_test() {
        assertEquals("Accessing the book: BookB", libAdmin.accessBook("BookB"));
    }
}
