package com.nt.CollectionFramework;

import java.util.Collections;
import java.util.LinkedList;

public class LinkedList03FromCollectionFramework {

	public static void main(String[] args) {
		
		LinkedList<String> list = new LinkedList<String>();
		
		//ADD FIRST
		list.addFirst("a");
		list.addFirst("r");
		list.addFirst("a");
		list.addFirst("a");
		list.addFirst("w");
		list.addFirst("S");
		list.addFirst("S");
		
		
		System.out.println(list);
		
		
		//ADD LAST
		list.addLast("J");
		
		System.out.println(list);
		
		
		//ONLY ADD
		
		list.add("J"); //by default when we use only add method this method add the element at the last in list
		
		System.out.println(list);
		
		
		//list size
		
		int size =list.size();
		
		
		System.out.println(size);
		
		//print all list
		
		for (int i = 0; i < list.size(); i++) {
			System.out.print(list.get(i)+" ->");
			
			
			
		}
		
		System.out.println("null");
		
		//delete first element
		list.removeFirst();
		System.out.println(list);
		
		//delete last element
		
		list.removeLast();
		System.out.println(list);
		
		
		
		list.remove(3);
		System.out.println(list);
		
		
		//reverse the list 
		
		Collections.reverse(list);
		System.out.println("Reversed LinkedList: " + list);
	}
}
