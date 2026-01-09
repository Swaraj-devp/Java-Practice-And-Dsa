package com.nt.ServiceImpl;

import com.nt.Service.NotificationService;

public class EmailNotification  implements NotificationService{

	@Override
	public void sendNotification(String message) {
		System.out.println("Email Notifications : " + message);
		
	}

	
}
