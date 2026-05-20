package com.example.demo.controller;

import com.example.demo.entity.Allocation;
import com.example.demo.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employee")
@RequiredArgsConstructor
@PreAuthorize("hasRole('EMPLOYEE')")
@CrossOrigin("*")
public class EmployeeController {

    private final AdminService adminService;

    @GetMapping("/{userId}/allocated-assets")
    public List<Allocation> getMyAllocatedAssets(@PathVariable Long userId) {
        return adminService.getEmployeeAllocatedAssets(userId);
    }
}