package com.studentmgmtsystemparametermethod;

import com.studentmgmtsystemparametermethod.AllStudent;
import com.studentmgmtsystemparametermethod.College;
import com.studentmgmtsystemparametermethod.Student;

public class University {
	public void displaySingleStudent(Student s)
	{
		System.out.println(s);
	}
	
	public void displayAllStudent(AllStudent all)
	{
		System.out.println(all);
//		System.out.println(all.pranav.rno+" "+all.pranav.name+" "+all.pranav.address);
//		System.out.println(all.pratik.rno+" "+all.pratik.name+" "+all.pratik.address);
//		System.out.println(all.disha.rno+" "+all.disha.name+" "+all.disha.address);
	}
	
	public static void main(String[] args) {
		College clg=new College();
		clg.addStudent();
		clg.addAllStudent();
	}

}
