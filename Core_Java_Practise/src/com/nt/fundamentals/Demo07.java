package com.nt.fundamentals;

import com.nt.Employee;

public class Demo07 {
     
	public static void main(String[] args) {
	//here create two objects of Employee class and add data into that
	//call show method and pass this two objects to display method
	Employee  e = new Employee(101, "swaraj", 1000);
	Employee e2 = new Employee(102, "siddanth", 1000);
	
	Demo07.show(e,e2);	
	
	}
	public static void show(Employee e, Employee e2){
	//do required changes to show method and display that data here
		
		System.out.println(e.getId()+"  "+e.getName() +" "+e.getSal());
		System.out.println(e2.getId()+"  "+e2.getName() +" "+e2.getSal());
	}
}
