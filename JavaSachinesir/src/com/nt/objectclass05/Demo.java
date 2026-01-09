package com.nt.objectclass05;

import com.nt.objectclass02.Employee;

public class Demo {

	/*
	 * 5.Create a Demo class and in the main method create an object of Employee
	 * class and add data into employee object using constructor.
	 */	
	
	
	public static void main(String[] args) {
		Employee  e  =new Employee(101, "shidhu", 1000000);
		
		System.out.println(e.getId()+" "+e.getName() +" "+e.getSalary());
	}
}
