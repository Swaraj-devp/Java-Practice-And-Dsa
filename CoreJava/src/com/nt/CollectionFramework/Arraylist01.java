package com.nt.CollectionFramework;

import java.util.ArrayList;
import java.util.Collections;

public class Arraylist01 {

	public static void main(String[] args) {

		ArrayList<Integer> al = new ArrayList<>();

		al.add(10);
		al.add(11);
		al.add(12);
		al.add(13);
		al.add(14);

		System.out.println(al);
		
		
		//get element
		
		int element =al.get(0);
		
		System.out.println(element);
		
		
		//add elment in between
		
		al.add(1,1);
		System.out.println(al);
		
		
		//set element
		
		al.set(0, 5);
		
		System.out.println(al);
		
		
		//delete element
		
		al.remove(2);
		System.out.println(al);
		
		
		//count element in array list
		
		int size =al.size();
		
		System.out.println(size);
		
		
		//loops
		
		
		for (int i = 0; i < al.size(); i++) {
			
			System.out.print(al.get(i)+" ");
		}
		System.out.println();
		
		
		//sorting 
		Collections.sort(al);
		
		System.out.println(al);
		
		
		//sort in reverse order
		Collections.sort(al, Collections.reverseOrder());
		
	}
}
