package ru.aston.hometask.module2;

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
}
