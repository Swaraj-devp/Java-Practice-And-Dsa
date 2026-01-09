package com.nt.objectclass02;

public class Employee {

	//2.Create an Employee class with id, name, salary field in common package.
	
	
	
	private int id;
	private String name;
	private int salary;
	
	public Employee() {
		// TODO Auto-generated constructor stub
	}
	public Employee(int id, String name, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	@Override
	public String toString() {
		
		return id + " ," +name + ", "+salary;
	}
	
	public static void main(String[] args) {
		Employee e  =new Employee(101, "sam", 10000);
		
		System.out.println(e.toString());
	}
}
