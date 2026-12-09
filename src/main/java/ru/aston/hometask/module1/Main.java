package ru.aston.hometask.module1;

public class Main {
    public static void main(String[] args) {
        Person nick = new Person("Nik", 22);

        ImmutablePerson immutablePerson = new ImmutablePerson(nick);

        nick.setName("Alex");

        System.out.println(immutablePerson.getData().getName());

        Person alex = immutablePerson.getData();
        alex.setName("John");

        System.out.println(immutablePerson.getData().getName());
        System.out.println(immutablePerson.toString());
        System.out.println("Hash code of Person is " + immutablePerson.hashCode());
        System.out.println("immutablePerson is equal to nick? " + immutablePerson.equals(nick));

        nick.setName("Nik");

        System.out.println("immutablePerson is equal to nick? " + immutablePerson.equals(nick));
    }
}
