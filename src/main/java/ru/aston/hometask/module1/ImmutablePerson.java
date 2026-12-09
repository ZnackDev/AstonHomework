package ru.aston.hometask.module1;

import java.util.Objects;

public final class ImmutablePerson {

    private final Person dataPerson;

    public ImmutablePerson(Person person) {
        this.dataPerson = new Person(person);
    }

    public Person getData() {
        return new Person(dataPerson);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dataPerson.getName(), dataPerson.getAge());
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == dataPerson){
            return true;
        }
        if (obj == null || dataPerson.getClass() != obj.getClass()){
            return false;
        }
        Person otherPerson = (Person) obj;
        return Objects.equals(dataPerson.getName(), otherPerson.getName())
                && dataPerson.getAge() == otherPerson.getAge();
    }

    @Override
    public String toString() {
        return "ImmutablePerson[name=" + dataPerson.getName() + ", age=" + dataPerson.getAge() + "]";
    }
}
