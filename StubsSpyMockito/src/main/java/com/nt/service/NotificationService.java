package com.nt.service;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {

	

	 public String notifyUser(String userId) {
	        String email = getUserEmail(userId); // This will be stubbed in test
	        return "Notification sent to " + email;
	    }

	  
	    protected String getUserEmail(String userId) {
	        return "realuser@example.com";
	    }

}
