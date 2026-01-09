package com.nt.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.Entity.AuditLog;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

}
