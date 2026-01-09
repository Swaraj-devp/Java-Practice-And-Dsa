package com.Task07;

import com.Task.Employee;

public class Demo {

	public static void main(String[] args) {

		Employee e =new Employee(101,"sam",1000);
		Employee e1 =new Employee(102, "ram", 1000);
		
		Demo d = new Demo();
		d.show(e, e1);
		d.display(e,e1);
		
		
	}

	public void display(Employee e, Employee e1) {
		
	}

	public void show(Employee e3,Employee e4) {
     		System.out.println(e3.getId()+" "+e3.getName()+" "+e3.getSal());
     		System.out.println(e4.getId()+" "+e4.getName()+" "+e4.getSal());
	}

	}

	