package com.epam.apifranquicias.domain.model;

import java.time.LocalDateTime;

public record SucursalProducto(
        Long sucursalProductoId,
        Long sucursalId,
        Long productoId,
        int stock,
        LocalDateTime fechaCreacion,
        LocalDateTime fechaActualizacion
) {}
