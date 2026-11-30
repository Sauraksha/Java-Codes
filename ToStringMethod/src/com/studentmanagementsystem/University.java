package com.studentmanagementsystem;

public class University {
	public static void main(String[] args) {
		

		System.out.println("==main method==");
		College college=new College();
		Student std=college.addStudent();
		System.out.println(std);
		
		System.out.println("==All Student==");
		
		AllStudent all1=new AllStudent();
		
		System.out.println(all1);
	
	}
}
