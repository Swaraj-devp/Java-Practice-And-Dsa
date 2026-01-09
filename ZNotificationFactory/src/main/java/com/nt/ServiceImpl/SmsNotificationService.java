package com.nt.ServiceImpl;

import com.nt.Service.NotificationService;

public class SmsNotificationService implements NotificationService{

	@Override
	public void sendNotification(String message) {
		System.out.println("Sending Sms : "+message);
		
	}

}
