package com.superthis;

public class B extends A{

	B()
	{
		this(true,"abc");
		System.out.println("Child Default Constructor");
	}
	
	B(int i)
	{
		super(false);
		System.out.println("Child Single parameter Constructor");
	}
	
	B(boolean flag,String s)
	{
		this(100);
		System.out.println("Child Two parameter Constructor");
	}
	
	public static void main(String[] args) {
		B b=new B();
	}
}


