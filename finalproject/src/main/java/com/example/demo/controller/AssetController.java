package com.example.demo.controller;

import com.example.demo.dto.AssetDto;
import com.example.demo.entity.Asset;
import com.example.demo.service.AssetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/assets")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AssetController {

    private final AssetService assetService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public Asset addAsset(@Valid @RequestBody AssetDto dto) {
        return assetService.addAsset(dto);
    }

    @GetMapping
    public List<Asset> getAllAssets() {
        return assetService.getAllAssets();
    }

    @GetMapping("/{id}")
    public Asset getAssetById(@PathVariable Long id) {
        return assetService.getAssetById(id);
    }

    @GetMapping("/search")
    public List<Asset> searchAssets(@RequestParam String keyword) {
        return assetService.searchAssets(keyword);
    }

    @GetMapping("/category/{categoryId}")
    public List<Asset> getAssetsByCategory(@PathVariable Long categoryId) {
        return assetService.getAssetsByCategory(categoryId);
    }

    @GetMapping("/available")
    public List<Asset> getAvailableAssets() {
        return assetService.getAvailableAssets();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Asset updateAsset(@PathVariable Long id, @Valid @RequestBody AssetDto dto) {
        return assetService.updateAsset(id, dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteAsset(@PathVariable Long id) {
        return assetService.deleteAsset(id);
    }
}