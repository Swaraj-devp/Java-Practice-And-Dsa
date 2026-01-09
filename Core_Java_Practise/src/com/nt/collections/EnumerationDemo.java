package com.nt.collections;

import java.util.Enumeration;
import java.util.Vector;

public class EnumerationDemo {

	public static void main(String[] args) {
		Vector v  = new Vector();
		
		v.add(10);
		v.add(20);
		v.addElement(30);
		v.add(12);
		v.add(50);
		v.add(16);
		
		Enumeration e = v.elements();
		
		while (e.hasMoreElements()) {
			int a = (int) e.nextElement();
			System.out.println(a);
		}
	}
}
