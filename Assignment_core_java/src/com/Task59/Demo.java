package com.Task59;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Demo {

	public static void main(String[] args) {

		ArrayList<Integer> al=new ArrayList<Integer>();
		al.add(10);
		al.add(5);
		al.add(7);
		al.add(9);
		
		Collections.sort(al, Comparator.naturalOrder());
		
		System.out.println("ascending order using compartor:"+al);
	}

}
