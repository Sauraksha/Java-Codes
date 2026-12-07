package com.student;

public class ArrayOfObjects {


	    public static void main(String[] args) {

	        // Create array of objects
	        Student s[] = new Student[3];

	        // Create individual objects
	        s[0] = new Student(101, "Amit", 85.5);
	        s[1] = new Student(102, "Rahul", 90.5);
	        s[2] = new Student(103, "Sneha", 95.0);

	        // Display all object details
	        for (int i = 0; i < s.length; i++) {

	            s[i].display();
	        }
	    
	    }
}