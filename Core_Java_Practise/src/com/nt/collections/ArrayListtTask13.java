package com.nt.collections;

import java.util.ArrayList;

public class ArrayListtTask13 {


		
		public static void main(String[] args) {
			ArrayList<Employee> al = new ArrayList<Employee>();
			al.add(new Employee(101, "sam", 1000));
			al.add(new Employee(102, "sameer", 2000));
			al.add(new Employee(103, "shyam", 3000));al.add(new Employee(104, "ram", 4000));
			al.add(new Employee(105, "ramesh", 5000));
			al.add(new Employee(106, "sameera", 60000));
			//create another three arrayLists which contains only id ,name ,salary of these Employees.
			 //example ArrayList<Integer> ids = …
			 //example ArrayList<String> names= ...
			
			
			ArrayList<Integer> al1 = new ArrayList<Integer>(); 
			for (Employee emp : al) {
				
				al1.add(emp.getId());
				
			}
				System.out.println("all ids" +al1);
			
			
			ArrayList<String> al2 = new ArrayList<String>(); 
        for (Employee emp : al) {
				al2.add("all names " + " "+ emp.getName());
			} 
        		System.out.println(al2);
			
			
			ArrayList<Integer> al3 = new ArrayList<Integer>(); 
			 for (Employee emp : al) {
					al3.add(emp.getSal());
				}
			 	System.out.println("all salary" +al3);
			
	}
}