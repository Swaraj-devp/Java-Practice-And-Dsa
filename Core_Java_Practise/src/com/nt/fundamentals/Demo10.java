package com.nt.fundamentals;

import com.nt.Employee;

public class Demo10 {

	//create Employee object with 101,sam,1000 data
	//display this object data by passing to show method
	//add 100 bonus in salary 
	//display this object data by passing to show method
	
	
	public static void main(String[] args) {
		Employee emp = new Employee(101, "Sam", 1200);
		
		Demo10 d = new Demo10();
		System.out.println(emp.getId()+" " +emp.getName() +" "+emp.getSal());
		d.show(emp);
		
	}
	
	private  void show(Employee ex) {
			
		ex.setId(103);
		System.out.println(ex.getId());

	}
}
