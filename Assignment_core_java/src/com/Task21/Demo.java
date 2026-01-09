package com.Task21;

import com.Task.Employee;

public class Demo {

	public static void m1(Employee e) {
		System.out.println("m1 method");
	}
	public static void main(String[] args) {

		Employee e =new Employee(101, "sam", 1000);
		Demo.m1(e);
		
	}

}
