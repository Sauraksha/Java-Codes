package com.parameterizedconstructor;

public class MainClass {

	public static void main(String[] args) {
		
		Student s=new Student(101,"sauraksha","lonavala",90.80,8390199127l,'A');
		System.out.println(s.rno);
		System.out.println(s.name);
		System.out.println(s.marks);
		System.out.println(s.address);
		System.out.println(s.contact);
		System.out.println(s.grade);
		
		Employee e=new Employee(100,"pranav",679000);
		System.out.println(e.eid);
		System.out.println(e.name);
		System.out.println(e.salary);
		
	}
	
	}
