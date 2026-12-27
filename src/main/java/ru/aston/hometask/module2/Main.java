package ru.aston.hometask.module2;

import java.util.List;

public class Main {

    static void main(String[] args) {

        StudentBooksFileReader fileReader = new StudentBooksFileReader();
        BookService bookService = new BookService();

        List<Student> studentList = fileReader.getStudentBooksFromFile("students.txt");

        System.out.println(bookService.findFirstBookPublicationYear(studentList));

    }

}
