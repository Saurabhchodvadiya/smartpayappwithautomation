package com.saurabh.SmartPay_BackEnd.repositories.system;

import org.springframework.data.jpa.repository.JpaRepository;

import com.saurabh.SmartPay_BackEnd.domain.entities.system.AuditLog;

import java.util.UUID;

public interface AuditLogRepository extends JpaRepository<AuditLog, UUID> {
}
