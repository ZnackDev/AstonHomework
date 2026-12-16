package ru.aston.hometask.module2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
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

            List<String> lines = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }

            for (String element : lines) {
                if (element.isBlank()) continue;

                String[] blocks = element.trim().split(";");
                String studentName = blocks[0].trim();
                List<Book> books = new ArrayList<>();

                for (int i = 1; i < blocks.length; i++) {
                    if (blocks[i].isBlank()) continue;
                    String[] booksElements = blocks[i].split("\\|");
                    if (booksElements.length != 3) continue;
                    String bookName = booksElements[0].trim();
                    int bookPages = Integer.parseInt(booksElements[1].trim());
                    int bookOfManufacture = Integer.parseInt(booksElements[2].trim());

                    books.add(new Book(bookName, bookPages, bookOfManufacture));
                }
                studentsList.add(new Student(studentName, books));
            }

        }catch (IOException | IllegalArgumentException e) {
            System.err.println("Не удалось прочитать файл: " + e.getMessage());
            return Collections.emptyList();
        }

        return studentsList;
    }

    public String findFirstBookYearOfManufacture(List<Student> studentList){
        return studentList.stream()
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
    }

}
