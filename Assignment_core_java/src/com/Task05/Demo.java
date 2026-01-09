package com.Task05;

import com.Task.Employee;

public class Demo {

	public static void main(String[] args) {

		Employee e=new Employee(101,"sam",1000);
		Demo d =new Demo();
	   d.show(e);	
	   
	}

	public void show(Employee e) {
      
		System.out.println(e.getId()+" "+ e.getName()+ " "+ e.getSal());
	}
	

}
