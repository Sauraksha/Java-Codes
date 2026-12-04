package com.access;

public class AccessModifier {


	

	    public int a = 10;       // Public
	    private int b = 20;      // Private
	    protected int c = 30;    // Protected
	    int d = 40;              // Default

	    public void display() {

	        System.out.println("Public: " + a);
	        System.out.println("Private: " + b);
	        System.out.println("Protected: " + c);
	        System.out.println("Default: " + d);
	    }

	    public static void main(String[] args) {

	        AccessModifier obj = new AccessModifier();

	        obj.display();
	    }
	}

