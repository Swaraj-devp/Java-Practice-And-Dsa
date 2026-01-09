package com.nt.Dto;

import com.nt.ServiceImpl.NotificationType;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class NotificationRequestDto {

	private NotificationType type;
	private String message;
	
}
	