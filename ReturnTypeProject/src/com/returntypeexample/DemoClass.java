package com.returntypeexample;

public class DemoClass {
public void m1()
{
	System.out.println("==m1 method==");
	
}
public int m2()
{
	System.out.println("==m2 method==");
	int k=900;//local variable
	return k;
}
public String m3()
{
	return "pranav";
}
public double m4()
{
	return 100.30;
}
public boolean m5()
{
	return true;
}
public char m6()
{
	return 's';
}
public static void main(String[] args) {
	DemoClass dc=new DemoClass();
	dc.m1();
	int i=dc.m2();
	System.out.println(i);
	String s=dc.m3();
	System.out.println(s);
	double d=dc.m4();
	System.out.println(d);
	boolean b=dc.m5();
	System.out.println(b);
	char c=dc.m6();
	System.out.println(c);
	
}
}
