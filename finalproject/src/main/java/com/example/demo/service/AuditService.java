package com.example.demo.service;

import com.example.demo.entity.Allocation;
import com.example.demo.entity.Audit;
import com.example.demo.entity.enums.AuditStatus;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.AllocationRepository;
import com.example.demo.repository.AuditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuditService {

    private final AuditRepository auditRepository;
    private final AllocationRepository allocationRepository;

    // Admin sends audit request to all employees
    public String sendAuditRequestToAllEmployees() {

        List<Allocation> allocations =
                allocationRepository.findByActiveTrue();

        for (Allocation allocation : allocations) {

            Audit audit = Audit.builder()
                    .auditDate(LocalDate.now())
                    .status(AuditStatus.PENDING)
                    .user(allocation.getUser())
                    .asset(allocation.getAsset())
                    .build();

            auditRepository.save(audit);
        }

        return "Audit request sent to all employees";
    }

    // Admin gets all audits
    public List<Audit> getAllAudits() {
        return auditRepository.findAll();
    }

    // Employee gets own audits
    public List<Audit> getEmployeeAudits(Long userId) {
        return auditRepository.findByUserId(userId);
    }

    // Employee submits remarks/problem
    // Status remains PENDING
    public Audit submitEmployeeRemarks(Long auditId, String remarks) {

        Audit audit = auditRepository.findById(auditId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Audit request not found"));

        audit.setEmployeeRemarks(remarks);
        audit.setStatus(AuditStatus.PENDING);

        return auditRepository.save(audit);
    }

    // Admin verifies audit
    public Audit verifyAuditByAdmin(Long auditId, String remarks) {

        Audit audit = auditRepository.findById(auditId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Audit request not found"));

        audit.setAdminRemarks(remarks);
        audit.setStatus(AuditStatus.VERIFIED);

        return auditRepository.save(audit);
    }

    // Admin rejects audit
    public Audit rejectAuditByAdmin(Long auditId, String remarks) {

        Audit audit = auditRepository.findById(auditId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Audit request not found"));

        audit.setAdminRemarks(remarks);
        audit.setStatus(AuditStatus.REJECTED);

        return auditRepository.save(audit);
    }

    // Admin updates remarks only
    public Audit updateAdminRemarks(Long auditId, String remarks) {

        Audit audit = auditRepository.findById(auditId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Audit request not found"));

        audit.setAdminRemarks(remarks);

        // Automatically verify after admin adds remarks
        audit.setStatus(AuditStatus.VERIFIED);

        return auditRepository.save(audit);
    }
}