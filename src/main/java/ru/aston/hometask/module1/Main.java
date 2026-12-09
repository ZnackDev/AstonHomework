package ru.aston.hometask.module1;

public class Main {
    public static void main(String[] args) {
        Person nick = new Person("Nik", 22);

        Immutable immutable = new Immutable(nick);

        nick.setName("Alex");

        System.out.println(immutable.getData().getName());

        Person alex = immutable.getData();
        alex.setName("John");

        System.out.println(immutable.getData().getName());

    }
}
