package com.nt.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ComparatorTaskDescendingSalary {
	//sort list in descending order of salary using sort method and Comparator
	
	public static void main(String[] args) {
		
		
			ArrayList<Employee> al = new ArrayList<Employee>();
			al.add(new Employee(102, "ram", 2000));
			al.add(new Employee(103, "shyam", 3000));
			al.add(new Employee(101, "sam", 10000));
			al.add(new Employee(104, "sameer", 40000));
				
			Collections.sort(al,new Comparator<Employee>(){
				
				@Override
				public int compare(Employee e1 ,Employee e2) {
					
					return Integer.compare(e2.getSal(),e1.getSal());
				}

	});
			 for (Employee emp : al) {
		            System.out.println(emp.getId() + " " + emp.getName() + " " + emp.getSal());
		        }		
	}
}
