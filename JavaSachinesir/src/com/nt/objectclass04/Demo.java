package com.nt.objectclass04;

import com.nt.objectclass02.Employee;

public class Demo {

	/*
	 * 4.Create a Demo class and in the main method create an object of Employee
	 * class and add data into that using the setter method and display its data.
	 */
    
	public static void main(String[] args) {
		Employee e = new Employee();
		
		e.setId(101);
		e.setName("swaraj");
		e.setSalary(130000);
		
		System.out.println(e.getId()+" "+e.getName() +" "+e.getSalary());
	}

}
