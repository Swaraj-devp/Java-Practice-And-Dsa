package com.Task51;

public class Test implements SimCard{

	public static void main(String[] args) {


	}
	
	@Override
	public void sms() {
		System.out.println("sms method called");
		
	}
	
	@Override
	public void call() {
		System.out.println("call method called");
	}

}
