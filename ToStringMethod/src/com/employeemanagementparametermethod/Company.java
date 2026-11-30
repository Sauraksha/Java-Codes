package com.employeemanagementparametermethod;

import com.employeemanagementparametermethod.AllEmployee;
import com.employeemanagementparametermethod.Department;
import com.employeemanagementparametermethod.Employee;

public class Company {
	public void displayEmployee(Employee e)
	 
	 {
		 System.out.println(e);
	 }
	 
	 public void displayAllEmployee(AllEmployee all)
	 {
		 System.out.println(all);
		 
	 }
	 
	 public static void main(String[] args) {
		
		 Department dept=new Department();
		 dept.addEmployee();
		 dept.AddAllEmployee();
	}

}
