package com.employeemanagementsystem;

public class Company {
	public static void main(String[] args) {
		Dept d=new Dept();
		Employee emp=d.addEmployee();
		System.out.println(emp);
		
		System.out.println("==All Student==");
		
		AllEmployee all1=new AllEmployee();
		
		System.out.println(all1);
		
	
	}
}
