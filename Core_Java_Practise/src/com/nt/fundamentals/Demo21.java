package com.nt.fundamentals;

import com.nt.Employee;

public class Demo21 {

	
	public static void m1(Employee e) {
		System.out.println("m1 method");
	}
	public static void main(String[] args) {
		Employee e = new Employee(); 
		Demo21.m1( e);
	}
}
