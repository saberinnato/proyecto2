package com.example.veterinariareactive.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table("veterinaria")
public record ProductoPerro(
        @Id
        Long id,
        String nombre,
        BigDecimal precio,
        Integer stock,
        @Column("created_at")
        LocalDateTime createdAt
) {}