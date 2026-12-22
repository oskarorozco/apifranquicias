package com.epam.apifranquicias.domain.model;

public record ProductoMayorStock(
        Long sucursalId,
        String sucursalNombre,
        Long productoId,
        String productoNombre,
        int stock
) {}
