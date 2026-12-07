
package com.logical;

class Student {

    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class GetClassDemo {

    public static void main(String[] args) {

        Student s1 = new Student(101, "Amit");

        // Using getClass() method
        System.out.println(s1.getClass());

        // Getting only class name
        System.out.println(s1.getClass().getName());

        // Getting simple class name
        System.out.println(s1.getClass().getSimpleName());
    }
}
