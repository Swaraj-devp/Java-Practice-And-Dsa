package com.nt.collections;

import java.util.ArrayList;

public class ArrayListTask03 {

	//create five Employee objects here
	//add those objects in ArrayList
	//pass this ArrayList to display function

	//do required changes to display method
	//display ArrayList data here
	
	
	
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
		
		ArrayListTask03.display(al);
	}
	
	public static void display(ArrayList<Employee> al) {
		
		for (Employee emp : al) {
			
			System.out.println(emp.getId() +" "+emp.getName()+" "+emp.getSal());
		}
		
	}
}
