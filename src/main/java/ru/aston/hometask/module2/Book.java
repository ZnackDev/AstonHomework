package ru.aston.hometask.module2;

public class Book {

    private String bookName;
    private int bookPages;
    private int bookYearOfManufacture;

    public Book(){

    }

    public Book( String bookName, int bookPages, int bookYearOfManufacture ){
        this.bookName = bookName;
        this.bookPages = bookPages;
        this.bookYearOfManufacture = bookYearOfManufacture;
    }

}
