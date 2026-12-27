package ru.aston.hometask.module2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class StudentBooksFileReader {

    public List<Student> getStudentBooksFromFile(String path) {
        List<Student> studentsList = new ArrayList<>();

        InputStream inputStream = StudentBooksFileReader.class
                .getClassLoader()
                .getResourceAsStream(path);

        if (inputStream == null) {
            throw new IllegalArgumentException("Файл не найден!");
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) continue;

                String[] blocks = line.trim().split(";");
                String studentName = blocks[0].trim();
                List<Book> books = new ArrayList<>();

                for (int i = 1; i < blocks.length; i++) {
                    if (blocks[i].isBlank()) continue;

                    String[] booksElements = blocks[i].split("\\|");

                    if (booksElements.length != 3) {
                        throw new IllegalArgumentException(
                                "Строка " + lineNumber +
                                        ", книга №" + (i) +
                                        ": некорректный формат книги"
                        );
                    }

                    String bookName = booksElements[0].trim();

                    int bookPages;
                    try {
                        bookPages = Integer.parseInt(booksElements[1].trim());
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException(
                                "Строка " + lineNumber +
                                        ", книга №" + i +
                                        ": некорректное количество страниц: " +
                                        booksElements[1]
                        );
                    }

                    int bookOfManufacture;
                    try {
                        bookOfManufacture = Integer.parseInt(booksElements[2].trim());
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException(
                                "Строка " + lineNumber +
                                        ", книга №" + i +
                                        ": некорректный год издания: " +
                                        booksElements[2]
                        );
                    }

                    books.add(new Book(bookName, bookPages, bookOfManufacture));
                }

                if (books.size() < 5) {
                    throw new IllegalArgumentException(
                            "Строка " + lineNumber +
                                    ": у студента " + studentName +
                                    " меньше пяти книг. Найдено: " + books.size()
                    );
                }

                studentsList.add(new Student(studentName, books));
            }

        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Не удалось прочитать файл: " + e.getMessage());
            return Collections.emptyList();
        }

        return studentsList;
    }
}

