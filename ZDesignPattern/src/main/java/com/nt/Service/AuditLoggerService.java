package com.nt.Service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.nt.Entity.AuditLog;
import com.nt.Repository.AuditLogRepository;

@Service
public class AuditLoggerService {

	
	private final AuditLogRepository auditLogRepository ;
	
	
	public AuditLoggerService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public void logToConsoleAndDb(String message) {
      
        LoggerSingleton.getInstance().log(message);

     
        AuditLog log = new AuditLog();
        log.setMessage(message);
        log.setTimestamp(LocalDateTime.now());
        auditLogRepository.save(log);
    }
}
