package com.employeemanagementparametermethod;

import com.employeemanagementparametermethod.AllEmployee;
import com.employeemanagementparametermethod.Company;
import com.employeemanagementparametermethod.Employee;

public class Department {
Company c=new Company();
	
	public void addEmployee()
	{
		Employee e= new Employee();
		System.out.println("add single employee");
		
		e.eid=10;
		e.name="pranav";
		e.salary=100000;
		
		c.displayEmployee(e);
		
		
	}
	
	public void AddAllEmployee()
	{
		
		AllEmployee all=new AllEmployee();
		
		System.out.println("Add mulitple emplyee");
		
		all.prakul.eid=10;
		all.prakul.name="prakul";
		all.prakul.salary=30000;
		
		all.disha.eid=20;
		all.disha.name="disha";
		all.disha.salary=89000;
		
		all.pooja.eid=40;
		all.pooja.name="pooja";
		all.pooja.salary=78000;
		
		c.displayAllEmployee(all);
		
	}


}
