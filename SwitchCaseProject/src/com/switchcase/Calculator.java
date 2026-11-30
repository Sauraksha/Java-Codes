package com.switchcase;
import java.util.Scanner;
public class Calculator {
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter first number");
		int a=sc.nextInt();
		
		System.out.println("operators (+,-,/,*,%)");
		char c=sc.next().charAt(0);
		
		System.out.println("enter second number");
		int b=sc.nextInt();
		
		switch(c) {
		
		case '+':
			System.out.println("the addition is"+(a+b));
			break;
			
		case '-':
			System.out.println("the substraction is"+(a-b));
			break;
			
		case '*':
			System.out.println("the multiplication is"+(a*b));
			break;
			
		case '/':
			System.out.println("the division is"+(a/b));
			break;
			
		case '%':
			System.out.println("the modulus is"+(a%b));
			break;
		}
		
	}

}
