package com.example.demo.controller;

import com.example.demo.entity.Allocation;
import com.example.demo.entity.User;
import com.example.demo.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@CrossOrigin("*")
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/employees")
    public List<User> getAllEmployees() {
        return adminService.getAllEmployees();
    }

    @DeleteMapping("/employees/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        return adminService.deleteEmployee(id);
    }

    @GetMapping("/assigned-assets")
    public List<Allocation> getAssignedAssets() {
        return adminService.getAssignedAssets();
    }

    @GetMapping("/employees/{userId}/assets")
    public List<Allocation> getEmployeeAllocatedAssets(@PathVariable Long userId) {
        return adminService.getEmployeeAllocatedAssets(userId);
    }
}
