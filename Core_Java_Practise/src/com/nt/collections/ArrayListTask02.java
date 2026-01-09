package com.nt.collections;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListTask02 {

	//create five Employee objects here
	//add those objects in ArrayList
	//display object data from ArrayList using Iterator
	
	
	public static void main(String[] args) {

		Employee e = new Employee(101, "sam", 1200);
		Employee e1 = new Employee(102, "ram", 1300);
		Employee e2 = new Employee(103, "riya", 1400);
		Employee e3 = new Employee(104, "siya", 1500);
		Employee e4 = new Employee(105, "samrth", 1600);
		
		
		ArrayList<Employee> al = new ArrayList<Employee>();
		al.add(e1);
		al.add(e2);
		al.add(e3);
		al.add(e4);
		al.add(e);
		
		
		for (Iterator<Employee> iterator = al.iterator(); iterator.hasNext();) {
			Employee emp = (Employee) iterator.next();
			System.out.println(emp.getId()+" "+emp.getName() +" "+ emp.getSal());
			
			
		}
	}
}
