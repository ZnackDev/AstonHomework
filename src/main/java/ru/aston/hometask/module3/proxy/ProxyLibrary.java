package ru.aston.hometask.module3.proxy;

import java.util.Objects;

public class ProxyLibrary implements Library {

    private RealLibrary realLibrary;
    private String userRole;

    public ProxyLibrary(String userRole) {
        this.userRole = userRole;
        realLibrary = new RealLibrary();
    }

    @Override
    public String accessBook(String bookName) {
        if (Objects.equals(userRole, "admin")) {
            return realLibrary.accessBook(bookName);
        } else {
            return "Access denied!";
        }
    }
}
