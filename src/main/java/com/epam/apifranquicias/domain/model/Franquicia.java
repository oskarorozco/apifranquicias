package com.epam.apifranquicias.domain.model;

import java.time.LocalDateTime;

public record Franquicia(
        Long franquiciaId,
        String nombre,
        LocalDateTime fechaCreacion,
        LocalDateTime fechaActualizacion
) {
    public Franquicia actualizarNombre(String nuevoNombre) {
        return new Franquicia(franquiciaId, nuevoNombre.trim(), fechaCreacion, LocalDateTime.now());
    }
}
