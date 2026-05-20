package com.example.demo.controller;

import com.example.demo.entity.Audit;
import com.example.demo.service.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/audits")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuditController {

    private final AuditService auditService;

    // Admin sends audit request to all employees who have active allocations
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/send")
    public String sendAuditRequestToAllEmployees() {
        return auditService.sendAuditRequestToAllEmployees();
    }

    // Admin views all audit requests
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<Audit> getAllAudits() {
        return auditService.getAllAudits();
    }

    // Employee views only his/her own audits
    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
    @GetMapping("/employee/{userId}")
    public List<Audit> getEmployeeAudits(@PathVariable Long userId) {
        return auditService.getEmployeeAudits(userId);
    }

    // Employee submits asset condition/problem remarks
    // Status remains PENDING
    @PreAuthorize("hasRole('EMPLOYEE')")
    @PutMapping("/{id}/employee-remarks")
    public Audit submitEmployeeRemarks(
            @PathVariable Long id,
            @RequestParam String remarks
    ) {
        return auditService.submitEmployeeRemarks(id, remarks);
    }

    // Admin verifies audit after checking employee remarks/asset condition
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/verify")
    public Audit verifyAuditByAdmin(
            @PathVariable Long id,
            @RequestParam String remarks
    ) {
        return auditService.verifyAuditByAdmin(id, remarks);
    }

    // Admin rejects audit after checking issue/asset condition
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/reject")
    public Audit rejectAuditByAdmin(
            @PathVariable Long id,
            @RequestParam String remarks
    ) {
        return auditService.rejectAuditByAdmin(id, remarks);
    }

    // Admin updates remarks without changing status
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/admin-remarks")
    public Audit updateAdminRemarks(
            @PathVariable Long id,
            @RequestParam String remarks
    ) {
        return auditService.updateAdminRemarks(id, remarks);
    }
}