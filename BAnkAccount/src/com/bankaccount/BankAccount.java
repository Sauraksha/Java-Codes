package com.bankaccount;

public class BankAccount {


	
	    private double balance = 10000;

	 
	    public void deposit(double amount) {

	        if (amount > 0) {
	            balance = balance + amount;
	            System.out.println("Amount deposited successfully");
	        }
	        else {
	            System.out.println("Invalid deposit amount");
	        }
	    }

	   
	    public void withdraw(double amount) {

	        if (amount > 0 && amount <= balance) {
	            balance = balance - amount;
	            System.out.println("Amount withdrawn successfully");
	        }
	        else {
	            System.out.println("Insufficient balance or invalid amount");
	        }
	    }

	 
	    public void checkBalance() {

	        System.out.println("Available Balance: " + balance);
	    }
	}

	

	    
	

