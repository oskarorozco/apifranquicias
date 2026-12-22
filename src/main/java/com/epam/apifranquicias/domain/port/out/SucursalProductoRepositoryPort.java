package com.epam.apifranquicias.domain.port.out;

import com.epam.apifranquicias.domain.model.SucursalProducto;

import java.util.Optional;

public interface SucursalProductoRepositoryPort {
    SucursalProducto guardar(SucursalProducto sucursalProducto);
    Optional<SucursalProducto> buscarPorSucursalYProducto(Long sucursalId, Long productoId);
    void eliminarPorSucursalYProducto(Long sucursalId, Long productoId);
}
