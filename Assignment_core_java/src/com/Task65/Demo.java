package com.Task65;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Demo {
////create third arrayList al2 which should be combination of both al and al1
	public static void main(String[] args) {

		ArrayList<Integer>al =new ArrayList<Integer>();
		al.add(10);
		al.add(7);
		al.add(5);
		al.add(16);
		al.add(7);
		al.add(16);
		
		ArrayList<Integer>al1=new ArrayList<Integer>();
		al1.add(100);
		al1.add(7);
		al.add(5);
		al.add(56);
		al.add(17);
		al.add(26);
		
		ArrayList<Integer>al2 =new ArrayList<Integer>();
		  al2.addAll(al); 
		  al2.addAll(al1);
		  
		  List<Integer>al3=Stream.concat(al.stream(), al1.stream()).collect(Collectors.toList());//using java 1.8 features
		 
		System.out.println("combined Arraylist al2:"+al2);
		System.out.println("____________________________________________________________________________");
		System.out.println("combined Arraylist al3:"+al3);

		
	}

}
