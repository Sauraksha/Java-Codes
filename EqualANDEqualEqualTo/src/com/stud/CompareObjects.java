package com.stud;

public class CompareObjects {
	

	    public static void main(String[] args) {

	        Student s1 = new Student(101, "Amit");
	        Student s2 = new Student(101, "Amit");
	        Student s3 = s1;

	        // Using == operator
	        System.out.println(s1 == s2);
	        System.out.println(s1 == s3);

	        // Using equals() method
	        System.out.println(s1.equals(s2));
	        System.out.println(s1.equals(s3));
	    }
}
