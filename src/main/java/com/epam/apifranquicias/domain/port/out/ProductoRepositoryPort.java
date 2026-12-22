package com.epam.apifranquicias.domain.port.out;

import com.epam.apifranquicias.domain.model.Producto;

import java.util.Optional;

public interface ProductoRepositoryPort {
    Producto guardar(Producto producto);
    Optional<Producto> buscarPorId(Long productoId);
}
