package ru.aston.hometask.module2;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Student {

    private final String studentName;
    private final List<Book> books;

    public Student(String studentName, List<Book> books) {
        this.studentName = Objects.requireNonNull(studentName, "Name must not be null");
        if (books == null || books.size() < 5) {
            throw new IllegalArgumentException("The list of books is empty or contains fewer than 5 items.");
        }
        this.books = List.copyOf(books);
    }

    public String getStudentName() {
        return studentName;
    }

    public List<Book> getBooks() {
        return books;
    }

    @Override
    public String toString() {
        List<String> bookNames = new ArrayList<>();
        for (Book book : books) {
            bookNames.add(book.getTitle());
        }
        return "Student{" +
                "studentName='" + studentName + '\'' +
                ", books=" + bookNames +
                '}';
    }
}
