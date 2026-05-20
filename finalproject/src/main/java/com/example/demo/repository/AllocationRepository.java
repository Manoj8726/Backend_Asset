package com.example.demo.repository;

import com.example.demo.entity.Allocation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AllocationRepository extends JpaRepository<Allocation, Long> {

    List<Allocation> findByUserId(Long userId);

    List<Allocation> findByActiveTrue();

    Optional<Allocation> findByAssetIdAndActiveTrue(Long assetId);
}