package com.nt.task19;

import com.nt.task17.Employee;

public class Demo {
	/*
	 * 16.Create a Demo class with three static variables id,name,salary with empty
	 * data. Now in the main method, create an object of Employee class with 1,
	 * “sam”, 1000 details. Now take data from object and store them in those static
	 * variables and then print static variables.
	 */
	
	static int id;
	static String name;
	static int sal;
	
	
	public static void main(String[] args) {
		
		Employee e  =new Employee(1,"sam",1000);
		Demo.id =e.getId();
		Demo.name =e.getName();
		Demo.sal =e.getSal();
		
		System.out.println(Demo.id+" "+Demo.name+" "+Demo.sal);
		
	}
}
