package com.example.demo.service;

import com.example.demo.dto.ServiceRequestDto;
import com.example.demo.entity.Asset;
import com.example.demo.entity.ServiceRequest;
import com.example.demo.entity.User;
import com.example.demo.entity.enums.ServiceStatus;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mapper.ServiceRequestMapper;
import com.example.demo.repository.AssetRepository;
import com.example.demo.repository.ServiceRequestRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceRequestService {

    private final ServiceRequestRepository serviceRequestRepository;
    private final UserRepository userRepository;
    private final AssetRepository assetRepository;
    private final ServiceRequestMapper serviceRequestMapper;

    public ServiceRequest raiseServiceRequest(ServiceRequestDto dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        Asset asset = assetRepository.findById(dto.getAssetId())
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found"));

        ServiceRequest request = serviceRequestMapper.toEntity(dto);

        request.setUser(user);
        request.setAsset(asset);
        request.setRequestDate(LocalDate.now());
        request.setStatus(ServiceStatus.PENDING);

        return serviceRequestRepository.save(request);
    }

    public List<ServiceRequest> getAllServiceRequests() {
        return serviceRequestRepository.findAll();
    }

    public List<ServiceRequest> getEmployeeServiceRequests(Long userId) {
        return serviceRequestRepository.findByUserId(userId);
    }

    public ServiceRequest updateServiceStatus(Long id, ServiceStatus status, String remarks) {

        ServiceRequest request = serviceRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service request not found"));

        request.setStatus(status);
        request.setAdminRemarks(remarks);

        return serviceRequestRepository.save(request);
    }
}
