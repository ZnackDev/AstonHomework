package ru.aston.hometask.module2;

import java.util.Comparator;
import java.util.List;

public class BookService {

    public String findFirstBookPublicationYear(List<Student> studentList) {
        return studentList.stream()
                .peek(System.out::println)
                .flatMap(student -> student.getBooks().stream())
                .sorted(Comparator.comparingInt(Book::getPages))
                .distinct()
                .filter(book -> book.getPublicationYear() > 2000)
                .limit(3)
                .map(Book::getPublicationYear)
                .findFirst()
                .map(year -> "Год выпуска найденной книги: " + year)
                .orElse("Книга, выпущенная после 2000 года, отсутствует");
    }

}
