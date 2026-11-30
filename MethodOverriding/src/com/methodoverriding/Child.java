package com.methodoverriding;



public class Child extends Parent {
	
	
	@Override
		public void m1() {
		System.out.println("override method in child class");	
				}

	public void m3()
	{
		
		System.out.println("m3 method of child class");
	}
	
	public static void main(String[] args) {
		
		Parent p=new Parent();
		p.m1();
		p.m2();
		
		Child c=new Child();
		c.m1();
		c.m2();
		c.m3();
		
	}

}
