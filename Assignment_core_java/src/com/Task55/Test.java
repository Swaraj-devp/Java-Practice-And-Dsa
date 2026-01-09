package com.Task55;

import java.util.ArrayList;

import com.Task.Employee;

public class Test {

	public static void main(String[] args) {

ArrayList<Employee>emplist= new ArrayList<Employee>();	
		
		emplist.add(new Employee(101, "swaraj", 100000));
		emplist.add(new Employee(102, "priyanka", 150000));
		emplist.add(new Employee(103, "mayuri", 150000));
		emplist.add(new Employee(104, "prashant", 100000));
		emplist.add(new Employee(105, "shidhu", 100000));
		
		display(emplist);
	}
	
	public static void display(ArrayList<Employee> emplist) {
		
		for(Employee e:emplist) {
			System.out.println("Emp_Id:"+e.getId()+",Name:"+e.getName()+",Salary"+e.getSal());
		}

		
		
	}

}
