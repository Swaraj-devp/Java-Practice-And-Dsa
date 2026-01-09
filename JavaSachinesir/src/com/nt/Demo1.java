package com.nt;

public class Demo1 {

	public static void main(String[] args) {
		Product p  =  new Product(100, "phone", 12000, 2);
		
		p.setPrice(100000);
		  
		System.out.println(p.getId() +" , " + p.getName() +"  ,"+p.getPrice() +"  ,"+ p.getQuantity());
		
		
	}
}
