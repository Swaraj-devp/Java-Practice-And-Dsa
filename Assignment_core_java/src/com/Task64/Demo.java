package com.Task64;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Demo {

//remove duplicates from list and display (insertion order should not change)
	public static void main(String[] args) {

		ArrayList<Integer>al=new ArrayList<Integer>();
		al.add(10);
		al.add(7);
		al.add(5);
		al.add(16);
		al.add(7);
		al.add(16);
		
		
		LinkedHashSet<Integer>uniqueSet= new LinkedHashSet<Integer>(al);
		ArrayList<Integer>resultList =new ArrayList<Integer>(uniqueSet);
		
		
		List<Integer>uniqueList=al.stream().distinct().collect(Collectors.toList());//using java 1.8 features
		Set<Integer>uniqueSet2=al.stream().distinct().collect(Collectors.toSet());//java 1.8 features
		
		System.out.println("List without Duplicates:"+resultList);
		System.out.println("unique list using list:"+uniqueList);
		System.out.println("unique list using set"+uniqueSet2);
	}

}
