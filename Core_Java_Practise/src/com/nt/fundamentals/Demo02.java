package com.nt.fundamentals;

import com.nt.Employee;

public class Demo02 {

	public static void main(String[] args) {
		
		Employee e = new Employee(102, "sam", 1000);
		
		System.out.println(e.getId() +" "+e.getName() +" "+e.getSal());
	}
	
}
