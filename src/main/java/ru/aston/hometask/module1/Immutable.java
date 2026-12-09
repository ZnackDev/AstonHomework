package ru.aston.hometask.module1;

public final class Immutable {

    private final Person data;

    public Immutable(Person data) {
        this.data = new Person(
                data.getName(),
                data.getAge());
    }

    public Person getData(){
        return new Person(
                data.getName(),
                data.getAge());
    }
}
