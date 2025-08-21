package com.tienda.pantalones.domain.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record PantalonRequest(
        @NotBlank(message = "modelo es obligatorio") String modelo,
        @NotBlank(message = "talla es obligatoria") String talla,
        @NotBlank(message = "color es obligatorio") String color,
        @NotNull @DecimalMin(value = "0.0", inclusive = true, message = "precio debe ser >= 0") BigDecimal precio,
        @NotNull @Min(value = 0, message = "stock debe ser >= 0") Integer stock,
        @NotBlank(message = "codigoBarras es obligatorio") String codigoBarras,
        String marca,
        @NotNull(message = "categoriaId es obligatorio") Long categoriaId
) {}
