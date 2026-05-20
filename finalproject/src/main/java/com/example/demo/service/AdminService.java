package com.example.demo.service;

import com.example.demo.entity.Allocation;
import com.example.demo.entity.User;
import com.example.demo.entity.enums.Role;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.AllocationRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;
    private final AllocationRepository allocationRepository;

    public List<User> getAllEmployees() {
        return userRepository.findByRole(Role.EMPLOYEE);
    }

    public String deleteEmployee(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        userRepository.delete(user);

        return "Employee deleted successfully";
    }

    public List<Allocation> getAssignedAssets() {
        return allocationRepository.findByActiveTrue();
    }

    public List<Allocation> getEmployeeAllocatedAssets(Long userId) {
        return allocationRepository.findByUserId(userId);
    }
}