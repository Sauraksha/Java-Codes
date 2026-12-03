package com.accessmodifier2;
import com.accessmodifier1.ProtectedTest;
public class DemoClass extends ProtectedTest {

	public static void main(String[] args) {
		
		DemoClass d=new DemoClass();
		System.out.println(d.pid);
		System.out.println(d.name);
		d.m1();
	}
}
