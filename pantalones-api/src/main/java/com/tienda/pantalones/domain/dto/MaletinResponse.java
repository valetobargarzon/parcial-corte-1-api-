package com.tienda.pantalones.domain.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record MaletinResponse(
        Long id,
        String marca,
        BigDecimal precio,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}

