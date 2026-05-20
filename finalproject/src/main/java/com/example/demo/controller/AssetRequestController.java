package com.example.demo.controller;

import com.example.demo.dto.AssetRequestDto;
import com.example.demo.entity.AssetRequest;
import com.example.demo.service.AssetRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/asset-requests")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AssetRequestController {

    private final AssetRequestService assetRequestService;

    @PreAuthorize("hasRole('EMPLOYEE')")
    @PostMapping
    public AssetRequest requestAsset(@RequestBody AssetRequestDto dto) {
        return assetRequestService.requestAsset(dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<AssetRequest> getAllRequests() {
        return assetRequestService.getAllRequests();
    }

    @GetMapping("/employee/{userId}")
    public List<AssetRequest> getEmployeeRequests(@PathVariable Long userId) {
        return assetRequestService.getEmployeeRequests(userId);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{requestId}/approve")
    public AssetRequest approveRequest(@PathVariable Long requestId) {
        return assetRequestService.approveRequest(requestId);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{requestId}/reject")
    public AssetRequest rejectRequest(@PathVariable Long requestId) {
        return assetRequestService.rejectRequest(requestId);
    }

    @PreAuthorize("hasRole('EMPLOYEE')")
    @PutMapping("/return/{assetId}")
    public String returnAsset(@PathVariable Long assetId) {
        return assetRequestService.returnAsset(assetId);
    }
}