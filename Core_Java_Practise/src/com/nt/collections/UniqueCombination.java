package com.nt.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;

public class UniqueCombination {

	
	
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
		al1.add(56);
		al1.add(17);
		al1.add(26);
		//create third arrayList al2 which should be combination of both al and al1. al2 should contain unique value.
		
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        
       
       
        set.addAll(al1); 
        set.addAll(al); 

       
        ArrayList<Integer> al2 = new ArrayList<>(set);
        
        System.out.println(al2);
		}

}
