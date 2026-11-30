package com.switchcase;

public class StudentResult {
public static void main(String[] args) {
	StudentDetails sd1=new StudentDetails();
	sd1.setStudentDetails();
	float f=sd1.calculatePercentage();
	char c=sd1.grade();
	
	System.out.println("Student Name: " + sd1.s.name);
    System.out.println("Percentage: " + f + "%");
    System.out.println("Grade: " + c);

}
}
