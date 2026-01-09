package com.Task34;

import java.util.Scanner;

public class Demo {
	private int id;
	private String name;
	private int sal;

	public static void main(String[] args) {

		Demo d =new Demo();
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter Id of employee");
		int id =sc.nextInt();
		
		System.out.println("Enter name of employee");
		String name =sc.next();
		
		System.out.println("Enter salary of employee");
		int sal =sc.nextInt();
		
		d.setData(id,name,sal);
		
		d.show();
		
		sc.close();
		
		
	}
	
	public void setData(int id, String name, int sal) {
		this.id=id;
		this.name=name;
		this.sal=sal;
	}

	public void show() {

		System.out.println("Employee ID:"+id);
		System.out.println("Employee name:" +name);
		System.out.println("Employee salary:"+sal);
	}

}
