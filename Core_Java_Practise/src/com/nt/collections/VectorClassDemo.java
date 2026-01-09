package com.nt.collections;

import java.util.Vector;

public class VectorClassDemo {

	public static void main(String[] args) {
		
		Vector v = new Vector(25,5);
		  v.add(10);
		  v.addElement(20);
		  v.add(13);
		  v.addElement(40);
		  v.add(50);
		  v.addElement(60);
		  v.add(70);
		  v.addElement(80);
		  v.add(100);
		  v.addElement(90);
		  System.out.println(v.size());
		  System.out.println(v.capacity());
		  System.out.println(v);
	}
}
