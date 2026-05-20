package com.example.demo.service;

import com.example.demo.dto.AssetRequestDto;
import com.example.demo.entity.*;
import com.example.demo.entity.enums.AssetStatus;
import com.example.demo.entity.enums.RequestStatus;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mapper.AssetRequestMapper;
import com.example.demo.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AssetRequestService {

    private final AssetRequestRepository assetRequestRepository;
    private final UserRepository userRepository;
    private final AssetRepository assetRepository;
    private final AllocationRepository allocationRepository;
    private final AssetRequestMapper assetRequestMapper;
    
    
    
    public AssetRequest createRequest(AssetRequestDto dto) {

        AssetRequest request = assetRequestMapper.toEntity(dto);

        User user = new User();
        user.setId(dto.getUserId());

        Asset asset = new Asset();
        asset.setId(dto.getAssetId());

        request.setUser(user);
        request.setAsset(asset);

        return assetRequestRepository.save(request);
    }

    public AssetRequest requestAsset(AssetRequestDto dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        Asset asset = assetRepository.findById(dto.getAssetId())
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found"));

        if (asset.getStatus() != AssetStatus.AVAILABLE) {
            throw new RuntimeException("Asset is not available");
        }

        AssetRequest request = assetRequestMapper.toEntity(dto);

        request.setUser(user);
        request.setAsset(asset);
        request.setRequestDate(LocalDate.now());
        request.setStatus(RequestStatus.PENDING);

        return assetRequestRepository.save(request);
    }

    public List<AssetRequest> getAllRequests() {
        return assetRequestRepository.findAll();
    }

    public List<AssetRequest> getEmployeeRequests(Long userId) {
        return assetRequestRepository.findByUserId(userId);
    }

    public AssetRequest approveRequest(Long requestId) {

        AssetRequest request = assetRequestRepository.findById(requestId)
                .orElseThrow(() -> new ResourceNotFoundException("Asset request not found"));

        Asset asset = request.getAsset();

        if (asset.getStatus() != AssetStatus.AVAILABLE) {
            throw new RuntimeException("Asset already assigned");
        }

        request.setStatus(RequestStatus.APPROVED);

        asset.setStatus(AssetStatus.ASSIGNED);

        Allocation allocation = Allocation.builder()
                .assignedDate(LocalDate.now())
                .active(true)
                .user(request.getUser())
                .asset(asset)
                .build();

        allocationRepository.save(allocation);
        assetRepository.save(asset);

        return assetRequestRepository.save(request);
    }

    public AssetRequest rejectRequest(Long requestId) {

        AssetRequest request = assetRequestRepository.findById(requestId)
                .orElseThrow(() -> new ResourceNotFoundException("Asset request not found"));

        request.setStatus(RequestStatus.REJECTED);

        return assetRequestRepository.save(request);
    }

    public String returnAsset(Long assetId) {

        Allocation allocation = allocationRepository.findByAssetIdAndActiveTrue(assetId)
                .orElseThrow(() -> new ResourceNotFoundException("Active allocation not found"));

        Asset asset = allocation.getAsset();

        asset.setStatus(AssetStatus.AVAILABLE);

        allocation.setActive(false);
        allocation.setReturnDate(LocalDate.now());

        assetRepository.save(asset);
        allocationRepository.save(allocation);

        return "Asset returned successfully";
    }
}
