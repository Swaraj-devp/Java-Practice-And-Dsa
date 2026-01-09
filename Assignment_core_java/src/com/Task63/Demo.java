package com.Task63;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import com.Task.Employee;

public class Demo {

	////sort list in descending order of salary using sort method and Comparator
	public static void main(String[] args) {

		ArrayList<Employee>al=new ArrayList<Employee>();
		al.add(new Employee(102, "ram", 2000));
		al.add(new Employee(103, "shyam", 3000));
		al.add(new Employee(101, "sam", 10000));
		al.add(new Employee(104, "sameer", 40000));
		
		
		Collections.sort(al,Comparator.comparingInt(Employee::getSal).reversed());
		
		for(Employee e:al) {
			System.out.println("Employee ID:"+e.getId()+",Name:"+e.getName()+",Salary:"+e.getSal());
		}

	}

	}


