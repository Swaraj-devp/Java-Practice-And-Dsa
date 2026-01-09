package com.nt.collections;

import java.util.ArrayList;

public class ArrayListTask12 {


	public static void main(String[] args) {
	ArrayList<Employee> al = new ArrayList<Employee>();
	al.add(new Employee(101, "sam", 1000));
	al.add(new Employee(102, "sameer", 2000));
	al.add(new Employee(103, "shyam", 3000));
	al.add(new Employee(104, "ram", 4000));
	al.add(new Employee(105, "ramesh", 5000));
	al.add(new Employee(106, "sameera", 60000));
	//create another arrayList which contains only id of these Employees.
	
	
	ArrayList<Integer> al1 = new ArrayList<Integer>(); 
	
	
	for (Employee emp : al) {
		
		al1.add(emp.getId());
		
		
	}System.out.println(al1);
	
	}
	

}
