package com.student;


class Student {

    int id;
    String name;
    double percentage;

    // Parameterized constructor
    Student(int id, String name, double percentage) {

        this.id = id;
        this.name = name;
        this.percentage = percentage;
    }

    // Display method
    void display() {

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Percentage: " + percentage);
        System.out.println("-------------------");
    }



}


