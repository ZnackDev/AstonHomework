package ru.aston.hometask.module2;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class Main {

    static void main(String[] args) {

        List<Student> studentsList = new ArrayList<>();

        InputStream inputStream = Main.class
                .getClassLoader()
                .getResourceAsStream("students.txt");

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

        System.out.println(studentsList.get(1).toString());

    }

}
