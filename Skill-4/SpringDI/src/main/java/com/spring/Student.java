package com.spring;

public class Student {

    private int id;
    private String name;
    private String course;

    // Default constructor (needed for setter injection)
    public Student() {
    }

    // Constructor Injection
    public Student(int id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }

    // Setter Injection
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCourse(String course) { this.course = course; }

    public void display() {
        System.out.println(id + " " + name + " " + course);
    }
}