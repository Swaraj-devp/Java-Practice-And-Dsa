package com.nt.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.Dto.NotificationRequestDto;
import com.nt.Factory.NotificationFactory;
import com.nt.Service.NotificationService;

@RestController
@RequestMapping("/notify")
public class NotificationController {

	@PostMapping
	public String sendNotification(@RequestBody NotificationRequestDto request) {
		NotificationService service = NotificationFactory.getNotificationService(request.getType());
		service.sendNotification(request.getMessage());
		return "Notification sent!";
	}

}
