package com.example.demo.dto;

import lombok.Data;

@Data
public class AuditDto {

    private Long userId;
    private Long assetId;
    private String employeeRemarks;
    private String adminRemarks;
}
