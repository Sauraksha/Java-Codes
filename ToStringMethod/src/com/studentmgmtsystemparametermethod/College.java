package com.studentmgmtsystemparametermethod;

import com.studentmgmtsystemparametermethod.AllStudent;
import com.studentmgmtsystemparametermethod.Student;
import com.studentmgmtsystemparametermethod.University;

public class College {
University us=new University();
	
	
	public void addStudent()
	{
		Student std=new Student();
		System.out.println("single student data");
		std.rno=10;
		std.name="Sauraksha";
		std.address="Lonavala";
		
		us.displaySingleStudent(std);

}
	public void addAllStudent()
	{
		AllStudent all=new AllStudent();
		System.out.println("multiple student data");
		all.pranav.rno=10;
		all.pranav.name="pranav";
		all.pranav.address="pcmc";
		
		
		all.pratik.rno=20;
		all.pratik.name="pratik";
		all.pratik.address="pune";
		
		
		
		all.disha.rno=30;
		all.disha.name="disha";
		all.disha.address="lonavala";
		
		us.displayAllStudent(all);
	}
	
	
}


