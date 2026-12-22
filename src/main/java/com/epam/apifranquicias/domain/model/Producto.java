package com.epam.apifranquicias.domain.model;

import java.time.LocalDateTime;

public record Producto(
        Long productoId,
        String nombre,
        LocalDateTime fechaCreacion,
        LocalDateTime fechaActualizacion
) {
    public Producto actualizarNombre(String nuevoNombre) {
        return new Producto(productoId, nuevoNombre.trim(), fechaCreacion, LocalDateTime.now());
    }
}
