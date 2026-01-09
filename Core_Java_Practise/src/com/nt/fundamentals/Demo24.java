package com.nt.fundamentals;

import com.nt.Employee;

public class Demo24 {

	
	public static void m1(Employee e) {
		
		System.out.println(e.getId() +" "+e.getName() +" "+e.getSal());
		
	}
	
	public static void main(String[] args) {
		Employee e = new Employee(101, "swaraj", 12300);
		
		Demo24.m1(e);
	}
}

