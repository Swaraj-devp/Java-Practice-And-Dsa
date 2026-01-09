package com.nt.fundamentals;

import com.nt.Employee;

public class Demo25 {

	public static void m1(Object o) {
		Employee emp =(Employee)o;
		
		System.out.println(emp.getId()+" "+emp.getName() +" "+emp.getSal());//display data here
	}
	
	public static void main(String[] args) {
		
		Employee e = new Employee(103, "dada", 134000);
		
		Demo25.m1(e);
	}
}
