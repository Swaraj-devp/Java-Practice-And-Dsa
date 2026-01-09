package com.Task25;

import com.Task.Employee;

public class Demo {
	
	public static void m1(Object o) {
		 if (o instanceof Employee) {
			Employee e = (Employee) o;
			
			System.out.println(e.getId()+ " "+e.getName()+" "+e.getSal());
			
		}else {
			System.out.println("invalid object type");
		}
	}

	public static void main(String[] args) {

		Employee e =new Employee(101, "sam", 1000);
		
		m1(e);
	}
		

}
