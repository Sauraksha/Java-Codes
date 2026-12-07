package com.object;


class Student {

    int id;
    String name;

    Student(int id, String name) {

        this.id = id;
        this.name = name;
    }

    @Override
    public int hashCode() {

        return id;
    }



}


