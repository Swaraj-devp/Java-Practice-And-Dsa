package com.Task67;

import java.util.ArrayList;

import com.Task.Employee;

public class Demo {
////create another arrayList which contains only id of these Employees.
	public static void main(String[] args) {

		ArrayList<Employee>al=new ArrayList<Employee>();
		al.add(new Employee(101, "sam", 1000));
		al.add(new Employee(102, "sameer", 2000));
		al.add(new Employee(103, "shyam", 3000));
		al.add(new Employee(104, "ram", 4000));
		al.add(new Employee(105, "ramesh", 5000));
		al.add(new Employee(106, "sameera", 6000));
		
		
		ArrayList<Integer>idList =new ArrayList<Integer>();
		for(Employee emp :al) {
			idList.add(emp.getId());
			
		}
		
		System.out.println("Arraylist containing only IDs:"+idList);
		
		
	}

}
