package com.Task53;

import java.util.ArrayList;
import java.util.Iterator;

import com.Task.Employee;

public class Test {

	public static void main(String[] args) {

ArrayList<Employee>emplist= new ArrayList<Employee>();	
		
		emplist.add(new Employee(101, "swaraj", 100000));
		emplist.add(new Employee(102, "priyanka", 150000));
		emplist.add(new Employee(103, "mayuri", 150000));
		emplist.add(new Employee(104, "prashant", 100000));
		emplist.add(new Employee(105, "shidhu", 100000));
	
	
	Iterator<Employee>iterator=emplist.iterator();
	while(iterator.hasNext()) {

		Employee emp =iterator.next();
		System.out.println("Employee Id:"+emp.getId()+",Name:"+emp.getName()+",Salary:"+emp.getSal());
 }

}
}