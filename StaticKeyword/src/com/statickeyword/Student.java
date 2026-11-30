package com.statickeyword;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Student {

	int rNo=21;
	String name="Sauraksha";
	static String collegeName="NUTAN";
	
	public void m2()
	{
		System.out.println("==Non-Static==");
		System.out.println(collegeName);
	}
	
	public static void dateFormatter() throws ParseException{
		
		String inputDate="20260725";
		SimpleDateFormat inputFormat=new SimpleDateFormat("yyyymmdd");
		SimpleDateFormat outputFormat=new SimpleDateFormat("ddmmyyyy");
		Date date=inputFormat.parse(inputDate);
		String outputDate=outputFormat.format(date);
		System.out.println("origanal date:"+inputDate);
		System.out.println("Afer convert Date:"+outputDate);
		System.out.println(collegeName);
		Student s=new Student();
		System.out.println(s.rNo);
		
	}
	
	static
	{
		System.out.println("==Static Block==");
	}
	
	public static void main(String[] args) throws ParseException {
		Student s=new Student();
		System.out.println(s.rNo+" "+s.name+" "+Student.collegeName);
		Student.dateFormatter();
	}
	}

