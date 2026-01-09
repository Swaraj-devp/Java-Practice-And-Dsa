package com.nt.collections;

public class Employee implements Comparable<Employee>{

	private int id;
	
	private String name;
	
	
	private int sal;
	
	
	
	public Employee() {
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
	 @Override
	    public String toString() {
	        return "Employee{id=" + id + ", name='" + name + "', salary=" + sal + "}";
	    }

	    // Optionally override equals() and hashCode() if needed
	    @Override
	    public boolean equals(Object o) {
	        if (this == o) return true;
	        if (o == null || getClass() != o.getClass()) return false;
	        Employee employee = (Employee) o;
	        return id == employee.id;
	    }

	    @Override
	    public int hashCode() {
	        return Integer.hashCode(id);
	    }


	@Override
	public int compareTo(Employee other) {
		  return Integer.compare(this.id, other.id);
	}
	
	
}
