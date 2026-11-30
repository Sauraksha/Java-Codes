package com.oerridingrules;

public class Test {

	public static void main(String[] args) {
		System.out.println("A a=new B()");
		A a=new B();
		a.m1();
		a.m2();
		a.m3();
		System.out.println("----------------------");
		
		System.out.println("A b=new C()");
		A b=new C();
		b.m1();
		b.m2();
		b.m3();

		System.out.println("----------------------");
		
		System.out.println("B c=new C()");
		B c=new C();
		c.m1();
		c.m2();
		c.m3();
		c.m4();
		c.m5();
		
		System.out.println("----------------------");
		
		System.out.println("C c1=new C()");
		C c1=new C();
		c1.m1();
		c1.m2();
		c1.m3();
		c1.m4();
		c1.m5();
		c1.m6();
		c1.m7();
	
		
		
	}
}
