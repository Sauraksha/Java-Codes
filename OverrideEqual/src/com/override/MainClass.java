package com.override;

public class MainClass {


	    public static void main(String[] args) {

	        Book b1 = new Book(101, "Java");
	        Book b2 = new Book(101, "Java");
	        Book b3 = new Book(102, "Python");

	        System.out.println(b1.equals(b2));
	        System.out.println(b1.equals(b3));
	    }

}
