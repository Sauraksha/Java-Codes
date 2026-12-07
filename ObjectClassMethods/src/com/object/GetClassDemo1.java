package com.object;



public class GetClassDemo1 {
		

		    public static void main(String[] args) {

		        Student1 s1 = new Student1(101, "Amit");

		        // Using getClass() method
		        System.out.println(s1.getClass());

		        // Getting only class name
		        System.out.println(s1.getClass().getName());

		        // Getting simple class name
		        System.out.println(s1.getClass().getSimpleName());
		    }
		

		}


}
