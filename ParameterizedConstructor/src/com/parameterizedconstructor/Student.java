package com.parameterizedconstructor;

public class Student {
	
	int rno;
	String name;
	String address;
	double marks;
	long contact;
	char grade;
	
	public Student(int stdRno,String stdName,String stdAddress,double stdMarks,long stdContact,char stdGrade )
	{
		rno=stdRno;
		name=stdName;
		address=stdAddress;
		marks=stdMarks;
		contact=stdContact;
		grade=stdGrade;
	}
	

}
