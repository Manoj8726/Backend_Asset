package com.example.demo.dto;

import com.example.demo.entity.enums.IssueType;
import lombok.Data;

@Data
public class ServiceRequestDto {

    private Long userId;
    private Long assetId;
    private String description;
    private IssueType issueType;
}
