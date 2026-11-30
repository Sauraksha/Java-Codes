package com.overloading;

public class Bank {
	
	public void createAccount(long adharno)
	{
		System.out.println("Saving account is created");
	}
	
	public void createAccount(String panno)
	{
		System.out.println("Current account is created");
	}
	
	public void createAccount(long adharno1,long adharn2)
	{
		System.out.println("Joint  account is created");
	}
	
	public static void main(String[] args) {
		Bank b=new Bank();
		b.createAccount(1234567889);
		b.createAccount(456783987l,899996546l);
		b.createAccount("HDFC0003");
	}

}
