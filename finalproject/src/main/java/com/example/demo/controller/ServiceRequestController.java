package com.example.demo.controller;

import com.example.demo.dto.ServiceRequestDto;
import com.example.demo.entity.ServiceRequest;
import com.example.demo.entity.enums.ServiceStatus;
import com.example.demo.service.ServiceRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/service-requests")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ServiceRequestController {

    private final ServiceRequestService serviceRequestService;

    @PreAuthorize("hasRole('EMPLOYEE')")
    @PostMapping
    public ServiceRequest raiseServiceRequest(@RequestBody ServiceRequestDto dto) {
        return serviceRequestService.raiseServiceRequest(dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<ServiceRequest> getAllServiceRequests() {
        return serviceRequestService.getAllServiceRequests();
    }

    @GetMapping("/employee/{userId}")
    public List<ServiceRequest> getEmployeeServiceRequests(@PathVariable Long userId) {
        return serviceRequestService.getEmployeeServiceRequests(userId);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/status")
    public ServiceRequest updateServiceStatus(
            @PathVariable Long id,
            @RequestParam ServiceStatus status,
            @RequestParam(required = false) String remarks
    ) {
        return serviceRequestService.updateServiceStatus(id, status, remarks);
    }
}
