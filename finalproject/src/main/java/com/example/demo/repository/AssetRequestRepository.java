package com.example.demo.repository;

import com.example.demo.entity.AssetRequest;
import com.example.demo.entity.enums.RequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssetRequestRepository extends JpaRepository<AssetRequest, Long> {

    List<AssetRequest> findByUserId(Long userId);

    List<AssetRequest> findByStatus(RequestStatus status);
}
