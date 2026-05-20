package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.example.demo.entity.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    private String gender;

    @Email(message = "Enter valid email")
    @Column(unique = true, nullable = false)
    private String email;

    @JsonIgnore
    @NotBlank(message = "Password is required")
    private String password;

    private String contactNo;

    private String address;

    @Enumerated(EnumType.STRING)
    private Role role;

    @JsonIgnore
    @OneToMany(mappedBy = "user")
    private List<AssetRequest> assetRequests;

    @JsonIgnore
    @OneToMany(mappedBy = "user")
    private List<ServiceRequest> serviceRequests;

    @JsonIgnore
    @OneToMany(mappedBy = "user")
    private List<Allocation> allocations;

    @JsonIgnore
    @OneToMany(mappedBy = "user")
    private List<Audit> audits;
}
