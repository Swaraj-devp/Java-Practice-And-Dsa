package com.nt.collections;

import java.util.ArrayList;

public class ArrayListDemo {

	public static void main(String[] args) {
		
		ArrayList al = new ArrayList();
		al.add(10);
		al.add(20);
		
		System.out.println(al);
		
		ArrayList al1 = new ArrayList();
		al1.add(30);
		al1.add(40);
		al1.addAll(al);
		
		System.out.println(al1);
		
		
		ArrayList al3 = new ArrayList(al1);
		
		System.out.println(al3);
	}
}
