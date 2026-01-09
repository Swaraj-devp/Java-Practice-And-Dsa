package com.nt.collections;

import java.util.ArrayList;

public class CombinationOfArrayList {

	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(10);
		al.add(7);
		al.add(5);
		al.add(16);
		al.add(7);
		al.add(16);
		
		ArrayList<Integer> al1 = new ArrayList<Integer>();
		al1.add(100);
		al1.add(7);
		al1.add(5);
		al1.add(56);al1.add(17);
		al1.add(26);
		//create third arrayList al2 which should be combination of both al and al1. 
		
		ArrayList<Integer> al2 = new ArrayList<Integer>();
		al2.addAll(al);
		al2.addAll(al1);
		
		System.out.println(al2);
	}
}