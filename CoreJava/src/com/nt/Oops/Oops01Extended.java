package com.nt.Oops;

public class Oops01Extended {

	public static void main(String[] args) {

		Oops01 o = new Oops01();

		o.color = "red";

		o.type = "gel";

		o.write();

		Oops01 o2 = new Oops01();

		o2.color = "black";
		o2.type = "Ball pen";

		o.printColor();

		o2.printColor();

		System.out.println("_______________________________________");

		Oops01Etended02 student = new Oops01Etended02(null, 0);

		student.name = "swara";

		student.age = 21;

		student.printInfo();

	}
}
