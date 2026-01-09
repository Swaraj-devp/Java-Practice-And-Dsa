package com.nt.task02;

import com.nt.Product;

public class Demo {

	public static void main(String[] args) {
		Test  t  =new Test();
		
		
		Product p =t.getObject();	
		
		System.out.println(p.getId()+" "+ p.getName()+" "+ p.getPrice() +" "+ p.getQuantity() );
		
	}
	
}
