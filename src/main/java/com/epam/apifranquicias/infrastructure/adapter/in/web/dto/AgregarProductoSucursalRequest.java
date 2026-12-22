package com.epam.apifranquicias.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AgregarProductoSucursalRequest(
        Long productoId,
        @Size(max = 120, message = "El nombre no debe superar los 120 caracteres")
        String nombre,
        @NotNull(message = "El stock es obligatorio")
        @Min(value = 0, message = "El stock no puede ser negativo")
        Integer stock
) {}
