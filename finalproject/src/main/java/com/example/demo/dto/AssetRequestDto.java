package com.example.demo.dto;

import lombok.Data;

@Data
public class AssetRequestDto {

    private Long userId;
    private Long assetId;
    private String reason;
}
