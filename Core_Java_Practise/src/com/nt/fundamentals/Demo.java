package com.nt.fundamentals;

import com.nt.Employee;

public class Demo {

	
	public static void main(String[] args) {
		
		Employee e = new Employee(101, "swaraj", 1000);
		
		System.out.println(e.getId()+ " " +e.getName() +" "+ e.getSal());
	}
}
