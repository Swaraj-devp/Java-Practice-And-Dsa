package com.Task09;

import com.Task.Employee;

public class Demo {

	public static void main(String[] args) {
  
		Employee emp =new Employee(101, "sam", 1000);
		
		Demo.show(emp);
		emp.setSal(1000+100);

		System.out.println(emp.getId()+" "+ emp.getName()+" "+emp.getSal());
		
	}

	public static void show(Employee emp) {

		System.out.println(emp.getId()+" "+ emp.getName()+" "+emp.getSal());
	}

}
