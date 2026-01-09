package com.nt.collections;

import java.util.Comparator;

public class Product implements Comparator<Product> {
	
	int price;
	String name;
	public Product(int price, String name) {
		super();
		this.price = price;
		this.name = name;
	}
	
	public Product() {
		
	}
	
	@Override
	public int compare(Product p1,Product p2) {
		
		if(p1.price>p2.price) {
			return -1;
		}else if(p1.price<p2.price) {
			return 1;
		}else {
			return 0;
		}
	}

	
}
