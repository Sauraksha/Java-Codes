package com.accessmodifier1;

public class MainClass {

	public static void main(String[] args) {
		
		ProtectedTest pt=new ProtectedTest();
		System.out.println(pt.pid);
		System.out.println(pt.name);
		pt.m1();
	}
}
