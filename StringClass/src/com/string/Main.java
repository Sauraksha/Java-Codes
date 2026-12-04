package com.string;

public class Main {
	public static void main(String[] args) {
		
		String name="Sauraksha";
		int age=20;
		double salary=89.00;
	
	String s=" Hi i am akshay ";
	System.out.println(s);
	
	s=s.trim(); //remove spaces
	System.out.println(s);
	
	System.out.println(s.length());  //find length
	
	s=s.toUpperCase();  //convert in capital letters
	System.out.println(s);
	
	s=s.toLowerCase();  //convert in lowercase
	System.out.println(s);
	
	char[] arrayOfChar=s.toCharArray();  //convert string in char
	for(char c:arrayOfChar)
	{
		System.out.println(c);
	}
	
	String[] arrayOfStr=s.split("  "); //divide string 
	for(String string :arrayOfStr)
	{
		System.out.println(string);
	}
	
	String[] arrayOfStr1=s.split(" ",2); 
	for(String string :arrayOfStr1)
	{
		System.out.println(string);
	}
	
	System.out.println(s.startsWith("hi"));
	
	s=s.format("my name is %s and age is %d",name,age);  //Used to insert values into a string in a proper format.%s=string and %d=int
	System.out.println(s);
	
	s=s.valueOf(age);		//convert any primitive value iinto string
	System.out.println(s);
	System.out.println(s);
	
	s=s.valueOf(salary);
	System.out.println(s);
	
	String p="raj";
	String q="rani";
	String s5=String.join("-",p,q);
	
	
	s=s.join("-", "java","python","sql");  //Used to join multiple strings with a separator
	System.out.println(s);
	
	
	
	s=s.substring(2);		//Used to get a small part of an existing string.return String
	System.out.println(s);
	
	s=s.substring(1, 5);
	System.out.println(s);
	
	String s2="my name is sauraksha";   //Used to replace one character or word with another character or word
	s2=s2.replace("sauraksha", "pranav");
	System.out.println(s2);
	
	s2=s2.replace(s2, s);
	System.out.println(s2);
	
	String s3="java123";
	System.out.println(s3.replaceAll("[0-9]","a"));//Used to replace matching patterns in a string. It supports regular expressions.
	
	System.out.println(s3.isEmpty()); //Checks whether a string is empty or not
	
	System.out.println(s3.subSequence(2, 6));//Used to get a part of an existing string.returns char
	
	
			
	

}
}