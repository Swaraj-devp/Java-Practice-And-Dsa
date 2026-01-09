package com.nt.Abstarction;

public  abstract class  Vehicle {

	 // Abstract method (no implementation)
    public abstract void start();

    // Regular method with implementation
    public void stop() {
        System.out.println("Vehicle is stopping.");
    }
}