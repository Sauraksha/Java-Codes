package com.object;


	public class HashCodeDemo {

	    public static void main(String[] args) {

	        Student s1 = new Student(101, "Amit");
	        Student s2 = new Student(102, "Rahul");
	        Student s3 = new Student(101, "Amit");

	        System.out.println("HashCode of s1: " + s1.hashCode());
	        System.out.println("HashCode of s2: " + s2.hashCode());
	        System.out.println("HashCode of s3: " + s3.hashCode());
	    }
	}
