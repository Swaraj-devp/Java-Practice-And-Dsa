package com.nt.objectclass01;

public class Demo {

//1.Create a class which can hold id,name,fees,marks fields. Create objects and data into that and display it.
  
	private int id;
	private String name;
	private double fees;
	private double marks;
	public Demo(int id, String name, double fees, double marks) {
		super();
		this.id = id;
		this.name = name;
		this.fees = fees;
		this.marks = marks;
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
	public double getFees() {
		return fees;
	}
	public void setFees(double fees) {
		this.fees = fees;
	}
	public double getMarks() {
		return marks;
	}
	public void setMarks(double marks) {
		this.marks = marks;
	}
	
	
	public static void main(String[] args) {
		Demo d =new Demo(101, "sam", 12000, 88.66);
		
		System.out.println("id:"+ " "+d.getId() + "   name:"+d.getName() + "   fees:"+d.getFees()+"   marks: "+d.getMarks());
	}


}
