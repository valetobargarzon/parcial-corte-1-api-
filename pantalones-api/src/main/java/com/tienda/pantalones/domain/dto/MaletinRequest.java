package com.tienda.pantalones.domain.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record MaletinRequest(
        @NotBlank String marca,
        @NotNull @DecimalMin(value = "0.0", inclusive = true) BigDecimal precio
) {}
