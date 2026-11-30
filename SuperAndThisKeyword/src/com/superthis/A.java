package com.superthis;

public class A {
	

	

		A()
		{
			this("abc",100.0,23);
			System.out.println("Parent Default Constructor");
		}
		
		A(boolean flag)
		{
			this();
			System.out.println("Parent Single parameter Constructor");
		}
		
		A(String s,double d,int i)
		{
			this(67,true,"PQR",34.0);
			System.out.println("Parent Three parameter Constructor");
		}
		
		A(int i,boolean flag,String s,double d)
		{
			System.out.println("Parent Four parameter Constructor");
		}
	}

