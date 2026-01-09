package com.Task45;

public class Demo {
// write a program for explains diffrent access specifiers and its scope
	
	
	public int publi=10;
	private int privat=20;
	protected int protect=30;
	int defau=40;
	
	
	
	public void public_m() {
		System.out.println("public method called");
		
	}
	
	protected void protected_m() {
		System.out.println("protected method called");
	}
	
	private void private_m() {
		System.out.println("private method called");
		
	}

	 void default_m() {
		System.out.println("default method called");
	}
	
	public static void main(String[] args) {


		Demo d =new Demo();
	
		System.out.println("public method:"+d.publi);
		d.public_m();//public method
		
		System.out.println("_________________________");
		
		System.out.println("private method"+d.privat);
		d.private_m();
		
		System.out.println("_________________________");
		
		System.out.println("protected method:"+d.protect);
		d.protected_m();//protected method
		
		System.out.println("_________________________");
		
		System.out.println("default method:"+d.defau);
		d.default_m();
	}


}
