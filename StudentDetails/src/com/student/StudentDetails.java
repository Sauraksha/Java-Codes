package com.student;

public class StudentDetails {
int sid;
String name;
long contactNumber;
float percentage;
int fees;
byte age;
char grade;
StudentDetails()
{
    sid=1;
    name="Sauraksha";
	contactNumber=8390199127l;
	percentage=60.80f;
	fees=129000;
	age=27;


	
}
public void displayStudentDetails()
{
	StudentDetails s=new StudentDetails();
	System.out.println("Student id="+s.sid);
	System.out.println("Student Name="+s.name);
	System.out.println("Contact number="+s.contactNumber);
	System.out.println("Percentage="+s.percentage);
	System.out.println("Collage Fees="+s.fees);
	System.out.println("Age="+s.age);
	

	if (percentage>85)
	{
		
		grade='A';
	}
	else if(percentage<85 && percentage>75)
	{
		
		grade='B';
	}
	else if(percentage<75 && percentage>65)
	{
	
		grade='C';
	}
	else
	{
		
		grade='D';
	}
	System.out.println("student grade is="+grade);
	if(grade=='A')
	{
		System.out.println("Student did Exellant job in Exam.");
	}
	else if(grade=='B')
	{
		System.out.println("Student did Good job in Exam.");
	}
	else if(grade=='C')
	{
		System.out.println("Student did Average job in Exam.");
	}
	else if(grade=='D')
	{
		System.out.println("Student did poor job in Exam.");
	}
	else
	{
		System.out.println("Fail");
	}

	
}
public static void main(String[] args) {
	StudentDetails s1=new StudentDetails();
	s1.displayStudentDetails();
}
}
