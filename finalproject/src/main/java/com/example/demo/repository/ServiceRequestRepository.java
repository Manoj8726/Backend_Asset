package com.example.demo.repository;


import com.example.demo.entity.ServiceRequest;
import com.example.demo.entity.enums.ServiceStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceRequestRepository extends JpaRepository<ServiceRequest, Long> {

    List<ServiceRequest> findByUserId(Long userId);

    List<ServiceRequest> findByStatus(ServiceStatus status);
}
