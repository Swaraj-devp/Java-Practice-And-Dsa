package com.nt.Factory;

import com.nt.Service.NotificationService;
import com.nt.ServiceImpl.EmailNotification;
import com.nt.ServiceImpl.NotificationType;
import com.nt.ServiceImpl.PushNotificationService;
import com.nt.ServiceImpl.SmsNotificationService;

public class NotificationFactory {

	public static NotificationService getNotificationService(NotificationType type) {
	    switch (type) {
	        case EMAIL:
	            return new EmailNotification();
	        case SMS:
	            return new SmsNotificationService();
	        case PUSH:
	            return new PushNotificationService();
	        default:
	            throw new IllegalArgumentException("Unsupported notification type: " + type);
	    }
	}

}
