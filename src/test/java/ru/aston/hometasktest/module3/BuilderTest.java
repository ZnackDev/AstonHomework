package ru.aston.hometasktest.module3;

import org.junit.jupiter.api.Test;
import ru.aston.hometask.module3.builder.Person;

import static org.junit.jupiter.api.Assertions.*;

public class BuilderTest {

    private final Person person = new Person.Builder()
            .setName("Nik")
            .setAge(22)
            .setKind("Helicopter")
            .setLocation("military base")
            .build();


    @Test
    void test_PersonCreation() {
        assertNotNull(person);
    }

    @Test
    void test_PersonParams() {
        assertEquals("Nik", person.getName());
        assertEquals(22, person.getAge());
        assertEquals("Helicopter", person.getKind());
        assertEquals("military base", person.getLocation());

    }

}
