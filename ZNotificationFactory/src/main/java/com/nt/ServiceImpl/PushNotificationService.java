package com.nt.ServiceImpl;

import com.nt.Service.NotificationService;

public class PushNotificationService implements NotificationService{

	@Override
	public void sendNotification(String message) {
		System.out.println("Sending Push Notifications : "+message);
		
	}

	
}
