package com.nt.collections;

import java.util.LinkedHashSet;

public class LinkedHashsetClassDemo {

	public static void main(String[] args) {
		
		LinkedHashSet h = new LinkedHashSet();
		 h.add(10);
		 h.add(20);
		 h.add(30);
		 h.add(10);
		 
		 
		 System.out.println(h);
		 
		 LinkedHashSet h1 = new LinkedHashSet(20,0.90f);
		  h1.add(30);
		  h1.add(40);
		  System.out.println(h1);
		  
	}
}
