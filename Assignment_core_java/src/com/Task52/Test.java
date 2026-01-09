package com.Task52;

import java.util.ArrayList;

import com.Task.Employee;

public class Test {

	public static void main(String[] args) {

		ArrayList<Employee>emplist= new ArrayList<Employee>();	
		
		emplist.add(new Employee(101, "swaraj", 100000));
		emplist.add(new Employee(102, "priyanka", 150000));
		emplist.add(new Employee(103, "mayuri", 150000));
		emplist.add(new Employee(104, "shidhu", 90000));
		emplist.add(new Employee(105, "parshant", 100000));
	
	
	for(Employee emp:emplist) {
		System.out.println("Employee ID:"+emp.getId()+",Name:"+emp.getName()+",Salary:"+emp.getSal());
	}

}
	}
