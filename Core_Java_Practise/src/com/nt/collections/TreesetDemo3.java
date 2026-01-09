package com.nt.collections;

import java.util.TreeSet;

public class TreesetDemo3 {

	public static void main(String[] args) {
		TreeSet<Integer> t = new TreeSet<Integer>(new TreeSetDemo2());
		t.add(10);
		t.add(5);
		t.add(13);
		t.add(7);
		t.add(11);
		t.add(4);
		t.add(15);
		t.add(5);
		
		System.out.println(t);
	}
}
