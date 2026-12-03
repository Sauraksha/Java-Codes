package com.constructor;

public class College {

	Student s=new Student(10,"sauraksha","lonavala",28,90.8f);
	College()
	{
		System.out.println("Student Roll_no="+s.rno);
		System.out.println("Student Name="+s.name);
		System.out.println("Student Address="+s.address);
		System.out.println("Student Age="+s.age);
		System.out.println("Student mark="+s.marks);
	}
}
