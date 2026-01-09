package com.nt.collections;

import java.util.ArrayList;
import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args) {
		
		LinkedList l1 = new LinkedList();
		l1.add(10);
		l1.add(20);
		
		System.out.println(l1);
		ArrayList al = new ArrayList();
		
		al.add(10);
		al.add(50);
		
		System.out.println(al);
		LinkedList l2 = new LinkedList(al);
		System.err.println(l2);
		
		
	}
}
