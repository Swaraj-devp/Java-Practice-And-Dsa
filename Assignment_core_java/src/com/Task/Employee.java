package com.Task;

public class Employee implements Comparable<Employee>{
 private int id;
 private String name;
 private int sal;
public Employee(int id, String name, int sal) {
	super();
	this.id = id;
	this.name = name;
	this.sal = sal;
}

public Employee() {
	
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

@Override
public int compareTo(Employee otherEmployee) {
	return Integer.compare(this.id, otherEmployee.getId());

	
 }
@Override

public boolean equals(Object obj) {
	if(this == obj)return true;
	if(obj == null||getClass()!=obj.getClass())return false;
	Employee employee =(Employee)obj;
	return id ==employee.id;
	
}
@Override
public int hashCode() {
	return Integer.hashCode(id);
}

@Override
public String toString() {
	return "Employee{id="+id+ ",name='"+name+ ",salary='"+sal+'\''+'}';
			
}
}

 
 