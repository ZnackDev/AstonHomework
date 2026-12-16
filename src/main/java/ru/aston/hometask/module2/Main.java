package ru.aston.hometask.module2;

import java.util.Comparator;
import java.util.List;

public class Main {

    static void main(String[] args) {

        StudentBooksFileReader fileReader = new StudentBooksFileReader();

        List<Student> studentList = fileReader.getStudentBooksFromFile();

        String result = studentList.stream()
                .peek(System.out::println)
                .flatMap(student -> student.getBooks().stream())
                .sorted(Comparator.comparingInt(Book::getBookPages))
                .distinct()
                .filter(book -> book.getBookYearOfManufacture() > 2000)
                .limit(3)
                .map(Book::getBookYearOfManufacture)
                .findFirst()
                .map(year -> "Год выпуска найденной книги: " + year)
                .orElse("Книга, выпущенная после 2000 года, отсутствует");

        //System.out.println(result);

    }

}
