package com.encapsulation;

public class Main {
	public static void main(String[] args) {

        Car c = new Car();

        // Setting values
        c.setBrand("BMW");
        c.setPrice(5000000);

        // Getting values
        System.out.println("Car Brand: " + c.getBrand());
        System.out.println("Car Price: " + c.getPrice());
    }
}
