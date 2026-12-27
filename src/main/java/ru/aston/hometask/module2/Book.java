package ru.aston.hometask.module2;

import java.util.Objects;

public class Book {

    private String bookName;
    private int bookPages;
    private int bookYearOfManufacture;

    public Book() {

    }

    public Book(String bookName, int bookPages, int bookYearOfManufacture) {
        this.bookName = bookName;
        this.bookPages = bookPages;
        this.bookYearOfManufacture = bookYearOfManufacture;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public int getBookPages() {
        return bookPages;
    }

    public void setBookPages(int bookPages) {
        this.bookPages = bookPages;
    }

    public int getBookYearOfManufacture() {
        return bookYearOfManufacture;
    }

    public void setBookYearOfManufacture(int bookYearOfManufacture) {
        this.bookYearOfManufacture = bookYearOfManufacture;
    }

    @Override
    public String toString() {
        return "Book{" +
                "bookName='" + bookName + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return bookPages == book.bookPages
                && bookYearOfManufacture == book.bookYearOfManufacture
                && Objects.equals(bookName, book.bookName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookName, bookPages, bookYearOfManufacture);
    }
}
