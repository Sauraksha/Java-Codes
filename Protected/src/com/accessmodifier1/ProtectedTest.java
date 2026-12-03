package com.accessmodifier1;

public class ProtectedTest {
	
	protected ProtectedTest()
	{
		System.out.println();
	}

	protected int pid=200;
	protected String name="sauraksha";
	
	protected void m1()
	{
		System.out.println("protected m1 method");
	}
	
	public static void main(String[] args) {
		ProtectedTest pt=new ProtectedTest();
		System.out.println(pt.pid+" "+pt.name);
		pt.m1();
	}
}
