package com.student;

public class Main {
	

	    public static void main(String[] args) {

	        Student s1 = new Student(101, "Rahul");
	        Student s2 = new Student(101, "Rahul");
	        Student s3 = s1;

	       
	        System.out.println(s1 == s2);
	        System.out.println(s1 == s3);

	        // Using equals()
	        System.out.println(s1.equals(s2));
	        System.out.println(s1.equals(s3));
	    }
}
