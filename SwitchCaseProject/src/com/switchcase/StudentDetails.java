package com.switchcase;
import java.util.Scanner;

public class StudentDetails {
	Student s=new Student();
 public void setStudentDetails()
 {
	
	 
	 Scanner sc=new Scanner(System.in);
	 
	 System.out.println("Enter the name of students:");
	 String name=sc.next();
	 s.name=name;
	 
	 System.out.println("Enter the marks of all subject:");
	 
	 
	 System.out.println("Math=");
	 int maths=sc.nextInt();
	 s.maths = maths;
	 
	 System.out.println("science=");
	 int science=sc.nextInt();
	 s.science=science;
	 
	 
	 System.out.println("english=");
	 int english=sc.nextInt();
	 s.english=english;
	 
	 
	 System.out.println("physics=");
	 int physics=sc.nextInt();
	 s.physics=physics;
	 
	 
	 System.out.println("chemistry=");
	 int chemistry=sc.nextInt();
	 s.chemistry=chemistry;
 }
 public float calculatePercentage()
 {
	 //StudentDetails sd1=new StudentDetails();
	 //sd1.setStudentDetails();
	 //Student s=new Student();
	 float per=((s.maths+s.science+s.english+s.physics+s.chemistry)/500f)*100;
	 //System.out.println("the percentage of student is:"+per);
	 return per;
 }
 public char grade()
 {
//	 StudentDetails sd = new StudentDetails();
	 float per1=calculatePercentage();
	 System.out.println("the percentage is="+per1);
	 if(per1>85 && per1<=100)
	 {
		 return 'A';
	 }
	 else if(per1>75 && per1<=85)
	 {
		 return 'B';
	 }
	 else if(per1>65 && per1<=75)
	 {
		 return 'C';
	 }
	 else if(per1>35 && per1<=65)
	 {
		 return 'D';
	 }
	 else
	 {
		 return 'f';
	 }
 }
}
