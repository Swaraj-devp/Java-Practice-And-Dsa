package com.nt.task17;

public class Employee {
//14.Create one object of employee class with 1, ”sam”, 1000 details. Now create another object of employee class and data from object 1. And display data of the second object.
   private int id;
   private String name;
   private int sal;
   public Employee( ) {
	// TODO Auto-generated constructor stub
}
public Employee(int id, String name, int sal) {
	super();
	this.id = id;
	this.name = name;
	this.sal = sal;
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
public int getSal() {
	return sal;
}
public void setSal(int sal) {
	this.sal = sal;
}
public static void main(String[] args) {
	Employee  e  =new Employee(101, "sam", 1000);
   
	Employee  e1 =new Employee(e.id ,e.name,e.sal);
	
	System.out.println(e1.id +" "+e1.name+" "+e1.sal);

}
   
   
}
