package ru.aston.hometask.module3.proxy;

public class RealLibrary implements Library {
    @Override
    public String accessBook(String bookName) {
        return "Accessing the book: " + bookName;
    }
}
