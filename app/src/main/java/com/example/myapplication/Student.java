package com.example.myapplication;

public class Student {
    private String id;
    private String name;
    private String section;
    private long number;

    public Student(String id, String name, String section, long number) {
        this.id = id;
        this.name = name;
        this.section = section;
        this.number = number;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSection() {
        return section;
    }

    public long getNumber() {
        return number;
    }
}
