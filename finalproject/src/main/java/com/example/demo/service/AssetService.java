package com.example.demo.service;

import com.example.demo.dto.AssetDto;
import com.example.demo.entity.Asset;
import com.example.demo.entity.Category;
import com.example.demo.entity.enums.AssetStatus;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mapper.AssetMapper;
import com.example.demo.repository.AssetRepository;
import com.example.demo.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssetService {

    private final AssetRepository assetRepository;
    private final CategoryRepository categoryRepository;
    private final AssetMapper assetMapper;

    public Asset addAsset(AssetDto dto) {

        if (assetRepository.existsByAssetNo(dto.getAssetNo())) {
            throw new RuntimeException("Asset number already exists");
        }

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        Asset asset = assetMapper.toEntity(dto);

        asset.setCategory(category);

        if (asset.getStatus() == null) {
            asset.setStatus(AssetStatus.AVAILABLE);
        }

        return assetRepository.save(asset);
    }

    public List<Asset> getAllAssets() {
        return assetRepository.findAll();
    }

    public Asset getAssetById(Long id) {
        return assetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found"));
    }

    public List<Asset> searchAssets(String keyword) {
        return assetRepository.findByAssetNameContainingIgnoreCase(keyword);
    }

    public List<Asset> getAssetsByCategory(Long categoryId) {
        return assetRepository.findByCategoryId(categoryId);
    }

    public List<Asset> getAvailableAssets() {
        return assetRepository.findByStatus(AssetStatus.AVAILABLE);
    }

    public Asset updateAsset(Long id, AssetDto dto) {

        Asset existingAsset = assetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found"));

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        existingAsset.setAssetNo(dto.getAssetNo());
        existingAsset.setAssetName(dto.getAssetName());
        existingAsset.setModel(dto.getModel());
        existingAsset.setDescription(dto.getDescription());
        existingAsset.setImageUrl(dto.getImageUrl());
        existingAsset.setAssetValue(dto.getAssetValue());
        existingAsset.setManufacturingDate(dto.getManufacturingDate());
        existingAsset.setExpiryDate(dto.getExpiryDate());
        existingAsset.setStatus(dto.getStatus());
        existingAsset.setCategory(category);

        return assetRepository.save(existingAsset);
    }

    public String deleteAsset(Long id) {

        Asset asset = assetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found"));

        assetRepository.delete(asset);

        return "Asset deleted successfully";
    }
}
