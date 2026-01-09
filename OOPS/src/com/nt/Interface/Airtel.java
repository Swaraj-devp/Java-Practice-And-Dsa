package com.nt.Interface;

public class Airtel implements SimCard {

    @Override
    public void sms() {
        System.out.println("Airtel SMS specific logic");
    }

    @Override
    public void videoCall() {
        System.out.println("Airtel video call specific logic");
    }

    @Override
    public void call() {
        System.out.println("Airtel call specific logic");
    }
    
    public static void main(String[] args) {
		
    	Airtel a = new Airtel();
    	
    	a.sms();
    	a.call();
    	a.videoCall();
    	 a.videocall();  // Default method from interface (not overridden)
    	 
	}
}
