package com.nt.collections;

import java.util.ArrayList;

public class ArrayListTask13 {

	
	public static void main(String[] args) {
		 
		ArrayList<Employee> al = new ArrayList<Employee>();
		al.add(new Employee(101, "sam", 10000));
		al.add(new Employee(102, "sameer", 2000));
		al.add(new Employee(103, "shyam", 30000));
		al.add(new Employee(104, "ram", 4000));
		al.add(new Employee(105, "ramesh", 15000));
		al.add(new Employee(106, "sameera", 60000));
		//create another arrayList which contains Employees whose salary is more than 5000
		//display new list
		
		
		ArrayList<Employee> al1 = new ArrayList<Employee>();
		for (Employee emp : al) {
			
		if (emp.getSal() > 5000) {
			
			al1.add(emp);
		}
		}
		for (Employee emp1 : al1) {
			
			System.out.println(emp1.getId()+" "+emp1.getName() +" "+emp1.getSal());
	
			
		}
		
		}
}
