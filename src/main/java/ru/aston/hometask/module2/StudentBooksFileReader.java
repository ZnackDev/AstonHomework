package ru.aston.hometask.module2;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class StudentBooksFileReader {

    public List<Student> getStudentBooksFromFile() {
        List<Student> studentsList = new ArrayList<>();

        InputStream inputStream = StudentBooksFileReader.class
                .getClassLoader()
                .getResourceAsStream("students.txt");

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

        } catch (Exception e) {
            e.printStackTrace();
        }

        return studentsList;
    }

}
