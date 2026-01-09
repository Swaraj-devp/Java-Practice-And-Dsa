package com.nt.Array;

public class ArrayOperation {

	public static void main(String[] args) {
		
	
	ArrayAdtInter  array = new ArrayAdt(10);
	
	
	array.insert(20);
	
	array.insert(30);
	
	array.insert(321);
	
	System.out.println("Array Size " +array.getSize());
	
	array.traverse();
	
	array.update(1, 20);
	
	array.traverse();
	
	
	int searchIndex =array.search(321);
	
	System.out.println("Serch Index Of 321: "+ searchIndex);
	
	array.delete(1);
	
	
	array.traverse();
	}	
}
