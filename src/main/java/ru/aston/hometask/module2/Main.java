package ru.aston.hometask.module2;

import java.util.List;

public class Main {

    static void main(String[] args) {

        StudentBooksFileReader fileReader = new StudentBooksFileReader();

        List<Student> studentList = fileReader.getStudentBooksFromFile("students.txt");

        System.out.println(fileReader.findFirstBookYearOfManufacture(studentList));

    }

}
