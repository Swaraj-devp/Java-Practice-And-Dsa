package com.nt.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class DescendingUsingCoparator {

	public static void main(String[] args) {
		
		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(10);
		al.add(5);
		al.add(7);
		al.add(9);
		//sort list in descending order using Comparator
		
		Collections.sort(al,Comparator.reverseOrder());
		
		System.out.println(al);
	}
}
