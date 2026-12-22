package com.epam.apifranquicias.domain.model;

import java.time.LocalDateTime;

public record Sucursal(
        Long sucursalId,
        Long franquiciaId,
        String nombre,
        LocalDateTime fechaCreacion,
        LocalDateTime fechaActualizacion
) {
    public Sucursal actualizarNombre(String nuevoNombre) {
        return new Sucursal(sucursalId, franquiciaId, nuevoNombre.trim(), fechaCreacion, LocalDateTime.now());
    }
}
