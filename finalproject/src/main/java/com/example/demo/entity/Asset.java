package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.example.demo.entity.enums.AssetStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Asset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Asset number is required")
    @Column(unique = true)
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

    @Enumerated(EnumType.STRING)
    private AssetStatus status;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @JsonIgnore
    @OneToMany(mappedBy = "asset")
    private List<AssetRequest> assetRequests;

    @JsonIgnore
    @OneToMany(mappedBy = "asset")
    private List<ServiceRequest> serviceRequests;

    @JsonIgnore
    @OneToMany(mappedBy = "asset")
    private List<Allocation> allocations;

    @JsonIgnore
    @OneToMany(mappedBy = "asset")
    private List<Audit> audits;
}
