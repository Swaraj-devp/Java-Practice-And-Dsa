package com.nt.fundamentals;

import com.nt.Employee;

public class Demo26 {

	public static void m1(int i ,String s) {
		
		System.out.println(i+" "+s);
	}
	public static void main(String[] args) {
		
		Employee e =new Employee(101, "priyanka", 1500000);
		
		Demo26.m1(e.getId(),e.getName());
	}
}
