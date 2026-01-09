package com.nt.fundamentals;

import com.nt.collections.Employee;

public class Demo31 {

	
	public static void show(Employee e) {
		
		System.out.println(e.getId()+" "+e.getName()+" "+e.getSal());
		
	}
	
	public static void process(Employee emp) {
		
		emp.setId(101);
		emp.setName("swaraj");
		emp.setSal(1000);
		
		
	}
	
	public static void main(String[] args) {
		
		
		Employee e = new Employee();
		
		Demo31.process(e);
		Demo31.show(e);
		
	}
}
