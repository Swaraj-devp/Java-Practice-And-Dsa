package com.nt.collections;

import java.util.ArrayList;

public class GenericsDemo {

	public static void main(String[] args) {
		
		ArrayList<String> al = new ArrayList<String>();
		al.add("sam");
		al.add("ram");
		System.out.println(al);
		
		String name =al.get(1);
         System.err.println(name);
	}
}
