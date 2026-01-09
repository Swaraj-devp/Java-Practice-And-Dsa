package com.nt.Interface;

public interface SimCard {

	// Abstract methods (no body, must be implemented by classes)
	public void sms(); // Abstract method for SMS logic

	public void videoCall(); // Abstract method for video call logic

	public void call(); // Abstract method for call logic

	// Default method with an implementation
	default void videocall() {
		System.out.println("Initial video call logic.");
	}
}

/*
 * Abstract methods (sms(), videoCall(), call()): These methods don’t have
 * bodies in the interface and must be implemented by any class that implements
 * the interface. Default method (videocall()): This provides a default
 * implementation that can be used by classes without needing to override it,
 * but the class can still override it if needed.
 */