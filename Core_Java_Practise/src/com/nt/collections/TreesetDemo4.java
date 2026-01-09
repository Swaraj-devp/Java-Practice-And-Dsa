package com.nt.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TreesetDemo4 {

	public static void main(String[] args) {
		Product p1 =  new Product(170, "laptop");
		Product p2 = new Product(191, "phone");

		
		Product p3 = new Product(120, "watch");

		
		
		
		List<Product> al = new ArrayList<Product>();
		    al.add(p1);
		    al.add(p2);
		    al.add(p3);
		    
		    
		    Collections.sort(al,new Product());
		    
		    for(Product p :al) {
		    	System.out.println(p.name +" "+p.price);
		    }
	}
}
