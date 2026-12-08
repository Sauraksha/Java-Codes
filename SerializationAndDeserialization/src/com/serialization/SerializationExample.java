package com.serialization;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class SerializationExample {
	
	

	public static void main(String[] args) throws Exception{
		
		Student std=new Student(101,"sauraksha kedari","lonavala","sau@gmail.com","fgfdh567",50000.0,8765435678l);
		FileOutputStream file=new FileOutputStream("STD_INFO.txt");
		ObjectOutputStream obj=new ObjectOutputStream(file);
		
		obj.writeObject(std);
		System.out.println("student file is added");
		
	}

}
