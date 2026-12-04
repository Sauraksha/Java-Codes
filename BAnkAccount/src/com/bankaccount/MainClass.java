package com.bankaccount;

public class MainClass {
	public static void main(String[] args) {

        BankAccount b = new BankAccount();

        b.checkBalance();

        b.deposit(5000);

        b.withdraw(3000);

        b.checkBalance();
    

}
}