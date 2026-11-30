package com.employeemanagementsystem;

public class Dept {
	public Employee addEmployee()
	{
		Employee e=new Employee();
		e.eid=100;
		e.name="pranav";
		e.salary=500000;
		
		Employee e1=new Employee();
		e1.eid=200;
		e1.name="pratik";
		e1.salary=570000;
		return e1;
	}

	public AllEmployee addAllEmployee()
	{
		AllEmployee all=new AllEmployee();
		all.rahul.eid=300;
		all.rahul.name="Rahul";
		all.rahul.salary=78000;
		
		all.pankaj.eid=300;
		all.pankaj.name="Pakaj";
		all.pankaj.salary=80000;
		
		all.raj.eid=300;
		all.raj.name="Raj";
		all.raj.salary=75000;
		
		all.disha.eid=300;
		all.disha.name="Disha";
		all.disha.salary=90000;
		 return all;
	}
}
