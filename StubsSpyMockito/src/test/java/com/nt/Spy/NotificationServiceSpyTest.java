package com.nt.Spy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import com.nt.service.NotificationService;

@ExtendWith(MockitoExtension.class)
class NotificationServiceSpyTest {

	@Spy
	private NotificationService notificationService;

	@Test
	void testNotifyUser_withStubbedEmailMethod() {
	
		doReturn("stubbeduser@example.com").when(notificationService).getUserEmail("abc123");

		
		String result = notificationService.notifyUser("abc123");

		
		assertEquals("Notification sent to stubbeduser@example.com", result);

		
		verify(notificationService).getUserEmail("abc123");
	}
}
