package com.nt.fundamentals;

import com.nt.Employee;

public class Demo05 {

	//here create object of Employee class and add 101,sam,1000 data into that
	 //call show method and pass this created object to show method
	
	
	public static void show(Employee e) {
		
		
		System.out.println(e.getId()+" "+e.getName() +" "+e.getSal());
		
	}
	
	public static void main(String[] args) {
		
		Employee e  = new Employee(101, "sam", 1000);
		
		Demo05.show(e);
		
	}
}
