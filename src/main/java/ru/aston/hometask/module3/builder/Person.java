package ru.aston.hometask.module3.builder;

public class Person {
    private String name;
    private int age;
    private String kind;
    private String location;

    public Person(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.kind = builder.kind;
        this.location = builder.location;
    }

    public static class Builder {
        private String name;
        private int age;
        private String kind;
        private String location;

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setAge(int age) {
            this.age = age;
            return this;
        }

        public Builder setKind(String kind) {
            this.kind = kind;
            return this;
        }

        public Builder setLocation(String location) {
            this.location = location;
            return this;
        }

        public Person build() {
            return new Person(this);
        }
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getKind() {
        return kind;
    }

    public String getLocation() {
        return location;
    }
}
