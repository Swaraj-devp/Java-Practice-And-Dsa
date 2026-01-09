package com.nt.objectclass03;

import com.nt.objectclass02.Employee;

public class Demo {
 
	/*
	 * //3.Create a Demo class and in the main method create an object of the
	 * Employee class and display details in the main method itself.
	 */
	
	
	public static void main(String[] args) {
		Employee  e =new Employee(101, "swaraj", 1200000);
		
		System.out.println(e.getId()+",  "+e.getName()+",  "+e.getSalary());
	}
}
