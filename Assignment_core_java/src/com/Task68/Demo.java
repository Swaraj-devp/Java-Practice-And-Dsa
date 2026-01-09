package com.Task68;

import java.util.ArrayList;

import com.Task.Employee;

public class Demo {

	
	//create another three arrayLists which contains only id ,name ,salary of these 
	
	 //example ArrayList<Integer> ids = …
	 //example ArrayList<String> names= ...
	
	public static void main(String[] args) {

		ArrayList<Employee>al=new ArrayList<Employee>();
		al.add(new Employee(101, "sam", 1000));
		al.add(new Employee(102, "sameer", 2000));
		al.add(new Employee(103, "shyam", 3000));
		al.add(new Employee(104, "ram", 4000));
		al.add(new Employee(105, "ramesh", 5000));
		al.add(new Employee(106, "sameera", 6000));
		
		
		ArrayList<Integer>ids =new ArrayList<Integer>();
		ArrayList<String>names =new ArrayList<String>();
		ArrayList<Integer>sal =new ArrayList<Integer>();
		
		
		
		for(Employee emp :al) {
			ids.add(emp.getId());
			names.add(emp.getName());
			sal.add(emp.getSal());
					
		}
		
		System.out.println("Arraylist containing only IDs:"+ids);
		System.out.println("Arraylist containing only names:"+names);
		System.out.println("Arraylist containing only salary:"+sal);

		
	}

}
