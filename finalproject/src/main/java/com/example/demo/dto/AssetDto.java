package com.example.demo.dto;

import com.example.demo.entity.enums.AssetStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AssetDto {

    @NotBlank(message = "Asset number is required")
    private String assetNo;

    @NotBlank(message = "Asset name is required")
    private String assetName;

    private String model;

    private String description;

    private String imageUrl;

    @Positive(message = "Asset value must be greater than 0")
    private double assetValue;

    private LocalDate manufacturingDate;

    private LocalDate expiryDate;

    private AssetStatus status;

    private Long categoryId;
}