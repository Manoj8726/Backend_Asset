package com.example.demo.repository;

import com.example.demo.entity.Audit;
import com.example.demo.entity.enums.AuditStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuditRepository extends JpaRepository<Audit, Long> {

    List<Audit> findByUserId(Long userId);

    List<Audit> findByStatus(AuditStatus status);
}