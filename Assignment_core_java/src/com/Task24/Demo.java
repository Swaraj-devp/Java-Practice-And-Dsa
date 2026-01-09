package com.Task24;

import com.Task.Employee;

public class Demo {

	public static void m1(Employee e) {
		
		System.out.println(e.getId()+" "+ e.getName()+ " "+e.getSal());
	}
	public static void main(String[] args) {
		Employee emp =new Employee(101, "sam", 1000);
	 Demo.m1(emp);
	}

}
