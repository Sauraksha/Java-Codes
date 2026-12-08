package com.serialization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class DeserialiazableExample {
	
public static void main(String[] args) throws Exception{
		
	
		FileInputStream file=new FileInputStream("STD_INFO.txt");
		ObjectInputStream obj=new ObjectInputStream(file);
		
		Student std=(Student)obj.readObject();
		System.out.println(std);
		
		
	}
	

}
