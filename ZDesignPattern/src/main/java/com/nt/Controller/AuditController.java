package com.nt.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nt.Service.AuditLoggerService;

@RestController
@RequestMapping("/audit")
public class AuditController {

	private final AuditLoggerService loggerService;

	@Autowired
	public AuditController(AuditLoggerService loggerService) {
		this.loggerService = loggerService;
	}

	@PostMapping("/log")
	public String logMessage(@RequestParam String message) {
		loggerService.logToConsoleAndDb(message);
		return "Logged successfully!";
	}

}
