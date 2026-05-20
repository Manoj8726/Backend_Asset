package com.example.demo.repository;

import com.example.demo.entity.Asset;
import com.example.demo.entity.enums.AssetStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssetRepository extends JpaRepository<Asset, Long> {

    boolean existsByAssetNo(String assetNo);

    List<Asset> findByCategoryId(Long categoryId);

    List<Asset> findByAssetNameContainingIgnoreCase(String keyword);

    List<Asset> findByStatus(AssetStatus status);
}