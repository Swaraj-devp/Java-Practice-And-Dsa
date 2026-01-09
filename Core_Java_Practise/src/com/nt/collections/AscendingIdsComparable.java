package com.nt.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AscendingIdsComparable {

	public static void main(String[] args) {
		
		
			ArrayList<Employee> al = new ArrayList<Employee>();
			al.add(new Employee(102, "ram", 2000));
			al.add(new Employee(103, "shyam", 3000));
			al.add(new Employee(101, "sam", 10000));
			al.add(new Employee(104, "sameer", 40000));
			//sort list in ascending order of id's using sort method and Comparable
			
			 Collections.sort(al);
			
			 for (Employee emp : al) {
		            System.out.println(emp.getId() + " " + emp.getName() + " " + emp.getSal());
		            System.out.println(emp);
		        }
		    }
	}

