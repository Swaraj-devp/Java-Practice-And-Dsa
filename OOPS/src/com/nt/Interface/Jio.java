package com.nt.Interface;

public class Jio implements SimCard {

    @Override
    public void sms() {
        System.out.println("Jio SMS specific logic");
    }

    @Override
    public void videoCall() {
        System.out.println("Jio video call specific logic");
    }

    @Override
    public void call() {
        System.out.println("Jio call specific logic");
    }
    
    public static void main(String[] args) {
        Jio j = new Jio();  // Create a Jio object
        j.call();  // Call method from Jio class
        j.videoCall();  // Video call method from Jio class
        j.sms();  // SMS method from Jio class
        j.videocall();  // Default method from interface (not overridden)
    }
}
