package com.nt.Oops;

public class Oops01Etended02 {

	String name;

	int age;

	Oops01Etended02(String name, int age) {

		this.name = name;
		this.age = age;
		System.out.println("Constructor called");
	}

	public void printInfo() {

		System.out.println(this.name);
		System.out.println(this.age);

	}
}
