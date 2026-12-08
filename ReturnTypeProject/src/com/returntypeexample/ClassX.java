package com.returntypeexample;

public class ClassX {
	int i=10;
	int j;
	public ClassX m1() {
		ClassX x1=new ClassX();
		x1.i=100;
		x1.j=200;
		x1.i=1000;
		ClassX x3=new ClassX();
		x3.i=77;
		return x3;
	}
	public static void main(String[] args)
	{
		ClassX x=new ClassX();
		System.out.println(x.i+" "+x.j);
		
		ClassX x2=x.m1();
		System.out.println(x2.i+" "+x2.j);
	}
	

}
