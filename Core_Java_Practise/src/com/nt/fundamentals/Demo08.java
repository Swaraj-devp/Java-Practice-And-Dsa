package com.nt.fundamentals;

import com.nt.Employee;

public class Demo08 {
	
	
public static void main(String[] args) {
	
   Employee emp = new Employee(101, "sam", 1000);
Demo08.show(emp);
System.out.println(emp.getId()+" " + emp.getName() + " "+ emp.getSal());
}
public static void show(Employee ex) {
System.out.println(ex.getId() + " " + ex.getName() + " " + ex.getSal());
ex.setId(102);
ex.setName("swaraj");
}
}