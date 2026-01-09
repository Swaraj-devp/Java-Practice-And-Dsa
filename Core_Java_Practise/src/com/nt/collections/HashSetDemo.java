package com.nt.collections;

import java.util.ArrayList;
import java.util.HashSet;

public class HashSetDemo {

	public static void main(String[] args) {
		
		HashSet<Integer> h = new HashSet<Integer>();
		
		h.add(10);
		h.add(20);
		h.add(30);
		h.add(10);
		
		System.out.println(h);
		
		HashSet<Integer> h1 = new HashSet<Integer>(20);
		h1.add(10);
		h1.add(20);
		h1.add(20);
		
		System.out.println(h1);
		
		
		HashSet<Integer> h2 = new HashSet<>(20,0.90f);
		
		h2.add(10);
		h2.add(20);
		h2.add(20);
		System.out.println(h2);
		
		
		ArrayList al = new ArrayList<>();
		al.add(20);
		al.add(200);
		al.add(2000);
		al.add(20);
		
		System.out.println(al);
		
		HashSet h5 = new  HashSet(al);
		  h5.add(100);
		  h5.add(200);
		  h5.add(300);
		
		
	}
}
