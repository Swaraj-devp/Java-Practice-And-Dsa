package com.Task71;

import java.util.HashSet;
import java.util.Set;

import com.Task.Employee;

public class Demo {
//	 Create HashSet of Employees and make sure duplicates are not there
	
	public static void main(String[] args) {

	Set<Employee> emp =new HashSet<Employee>();
		emp.add(new Employee(101, "sam", 10000));
		emp.add(new Employee(102, "sameer", 2000));
		emp.add(new Employee(103, "shyam", 3000));
		emp.add(new Employee(104, "ram", 4000));
		emp.add(new Employee(105, "ramesh", 15000));
		emp.add(new Employee(105, "ramesh", 15000));
		emp.add(new Employee(106, "sameera", 60000));
		
		
		System.out.println("employee hashset:"+emp);
	}
	
	
}
