package com.nt.encapsulation;

// Class representing a Student
public class Student {
	private String name; // Private variable (hidden)
	private int age;

	String Class;
	// Constructor to initialize student
	private Student(String name, int age) {
		this.name = name;
		this.age = age;
	}

	// Getter method to get the student's name
	private String getName() {
		return name;
	}

	// Setter method to set the student's name
	private void setName(String name) {
		this.name = name;
	}

	// Getter method to get the student's age
	private int getAge() {
		return age;
	}

	// Setter method to set the student's age with validation
	private void setAge(int age) {
		if (age > 0) {
			this.age = age;
		} else {
			System.out.println("Invalid age!");
		}
	}

	public static void main(String[] args) {
		Student student = new Student("Swaraj", 21);

		// Accessing private data using getter methods
		System.out.println("Student Name: " + student.getName());
		System.out.println("Student Age: " + student.getAge());

		// Modifying private data using setter methods
		student.setName("Rahul");
		student.setAge(22);
		student.Class ="bcs";

		System.out.println("Updated Name: " + student.getName());
		System.out.println("Updated Age: " + student.getAge());
		System.out.println(student.Class);
	}
}
