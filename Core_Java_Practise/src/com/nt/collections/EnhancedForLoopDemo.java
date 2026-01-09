package com.nt.collections;

import java.util.ArrayList;

public class EnhancedForLoopDemo {

	
	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<Integer>();
		
		al.add(20);
		al.add(30);
		al.add(40);
		
		for (Integer i :al) {
			System.out.println(i);
		}
	}
}
