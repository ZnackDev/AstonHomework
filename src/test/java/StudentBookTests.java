import org.junit.jupiter.api.Test;
import ru.aston.hometask.module2.Book;
import ru.aston.hometask.module2.BookService;
import ru.aston.hometask.module2.Student;
import ru.aston.hometask.module2.StudentBooksFileReader;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StudentBookTests {
    private final StudentBooksFileReader reader = new StudentBooksFileReader();
    private final BookService bookService = new BookService();

    @Test
    void shouldReadStudentsAndBooksFromResourceFile() {

        List<Student> students = reader.getStudentBooksFromFile("students.txt");

        assertNotNull(students);
        assertFalse(students.isEmpty());
        for (Student student : students) {
            assertTrue(student.getBooks().size() >= 5,
                    "У студента должно быть минимум 5 книг: " + student.getStudentName());
        }
    }

    @Test
    void shouldReturnEmptyListWhenFileHasInvalidNumberFormat() {

        List<Student> students = reader.getStudentBooksFromFile("testFile");

        assertNotNull(students);
        assertTrue(students.isEmpty());
    }

    @Test
    void shouldFindFirstBookYearAfter2000SortedByPages() {

        List<Student> students = List.of(
                new Student("Алексей", List.of(
                        new Book("Книга А", 120, 1998),
                        new Book("Книга Б", 350, 2016),
                        new Book("Книга В", 200, 2000),
                        new Book("Книга Г", 500, 2021),
                        new Book("Книга Д", 400, 2010)
                ))
        );

        String result = bookService.findFirstBookPublicationYear(students);

        assertEquals("Год выпуска найденной книги: 2016", result);
    }

    @Test
    void shouldDeduplicateBooksBeforeFilteringAndLimiting() {

        Book shortestDuplicate1 = new Book("Дубликат", 100, 2005);
        Book shortestDuplicate2 = new Book("Дубликат", 100, 2005);
        Book secondBook = new Book("Вторая", 150, 2012);
        Book thirdBook = new Book("Третья", 200, 2018);
        Book fourthBook = new Book("Четвёртая", 250, 2022);
        Book fifthBook = new Book("Пятая", 300, 2024);

        List<Student> students = List.of(
                new Student("Студент 1", List.of(shortestDuplicate1, secondBook, thirdBook, fourthBook, fifthBook)),
                new Student("Студент 2", List.of(shortestDuplicate2, secondBook, thirdBook, fourthBook, fifthBook))
        );

        String result = bookService.findFirstBookPublicationYear(students);

        assertEquals("Год выпуска найденной книги: 2005", result);
    }

    @Test
    void shouldReturnMissingMessageWhenNoBooksAfter2000() {

        List<Student> students = List.of(
                new Student("Мария", List.of(
                        new Book("Старая 1", 100, 1980),
                        new Book("Старая 2", 150, 1995),
                        new Book("Граница 2000", 200, 2000),
                        new Book("Старая 4", 250, 1975),
                        new Book("Старая 5", 300, 1990)
                ))
        );

        String result = bookService.findFirstBookPublicationYear(students);

        assertEquals("Книга, выпущенная после 2000 года, отсутствует", result);
    }
}
