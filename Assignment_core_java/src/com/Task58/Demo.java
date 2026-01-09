package com.Task58;

import java.util.ArrayList;
import java.util.Collections;

public class Demo {

	public static void main(String[] args) {


		ArrayList<Integer> al=new ArrayList<Integer>();
		al.add(10);
		al.add(5);
		al.add(7);
		al.add(9);
		
		Collections.sort(al, Collections.reverseOrder());
		
		System.out.println(" descending order using comparator:"+al);
	}

}
