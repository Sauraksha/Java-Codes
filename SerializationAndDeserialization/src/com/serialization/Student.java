package com.serialization;

import java.io.Serializable;

public class Student implements Serializable {
	
	private int eid;
	private String name;
	private String address;
	public Student(int eid, String name, String address, String email, String password, double salary, long mobileNo) {
		super();
		this.eid = eid;
		this.name = name;
		this.address = address;
		this.email = email;
		this.password = password;
		this.salary = salary;
		this.mobileNo = mobileNo;
	}
	@Override
	public String toString() {
		return "Student [eid=" + eid + ", name=" + name + ", address=" + address + ", email=" + email + ", password="
				+ password + ", salary=" + salary + ", mobileNo=" + mobileNo + "]";
	}
	private String email;
	transient private String password;
	transient private double salary;
	transient private long mobileNo;
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public long getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(long mobileNo) {
		this.mobileNo = mobileNo;
	}

}
