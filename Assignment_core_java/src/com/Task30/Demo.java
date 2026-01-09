package com.Task30;

import com.Task.Employee;

public class Demo {

	public static Employee m1() {
		Employee emp =new Employee(101, "sam", 1000);
		
		return emp;
	}
	public static void main(String[] args) {

		Employee emp =m1();
		System.out.println(emp.getId()+ " "+ emp.getName()+ " "+emp.getSal());

		
	}

}
