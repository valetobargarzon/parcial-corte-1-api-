package com.tienda.pantalones.domain.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PantalonResponse(
        Long id,
        String modelo,
        String talla,
        String color,
        BigDecimal precio,
        Integer stock,
        String codigoBarras,
        String marca,
        Long categoriaId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
