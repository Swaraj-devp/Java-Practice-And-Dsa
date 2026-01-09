package com.nt.Service;

import java.time.LocalDateTime;

public class LoggerSingleton {

	private static LoggerSingleton instance;

	private LoggerSingleton() {
		// this is used for the when we dont want to create object from the outside that time we decalre constructor as a private 
	}

	public static LoggerSingleton getInstance() {
		
		if (instance == null) {
			synchronized (LoggerSingleton.class) {
				if (instance == null) {
					instance = new LoggerSingleton();
				}
			}
		}
		return instance;
	}

	public void log(String message) {
		System.out.println("[LOGGER] " + LocalDateTime.now() + " - " + message);
	}

}
