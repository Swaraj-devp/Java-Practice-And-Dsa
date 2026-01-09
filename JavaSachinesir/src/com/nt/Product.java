package com.nt;

public class Product {
	private int id;
	private String name;
	private float price;
	private  int quantity;
	
	public Product() {
		// TODO Auto-generated constructor stub
	}
	public Product(int id, String name, float price, int quantity) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public static void main(String[] args) {
		Product p = new Product();
		p.setId(101);
		p.setName("laptop");
		p.setPrice(51000);
		p.setQuantity(1);
		
		System.out.println(p.getId()+"   " + p.getName() +"    "+ p.getPrice() +"    "+ p.getQuantity() );
		
		
	}
	

}
