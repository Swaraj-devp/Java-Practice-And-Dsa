package com.Task69;

import java.util.ArrayList;

import com.Task.Employee;

public class Demo2 {

	
	public static void main(String[] args) {
		
		ArrayList<Employee> al =new ArrayList<Employee>();
		al.add(new Employee(101, "sam", 11000));
		al.add(new Employee(102, "ram",10));
		al.add(new Employee(103, "swara", 100000));
		
		ArrayList<Employee>salrylistbetn =new ArrayList<Employee>();
		
		for (Employee emp : al) {
			
			if (emp.getSal() >= 10000 && emp.getSal() <= 100000) {
			  
				salrylistbetn.add(emp);
			}

		}
		System.out.println("salbetween 10000 - 100000 "+ salrylistbetn);
		
	}
}
