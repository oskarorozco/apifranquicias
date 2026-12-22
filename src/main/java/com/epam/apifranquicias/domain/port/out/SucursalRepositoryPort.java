package com.epam.apifranquicias.domain.port.out;

import com.epam.apifranquicias.domain.model.Sucursal;

import java.util.Optional;

public interface SucursalRepositoryPort {
    Sucursal guardar(Sucursal sucursal);
    Optional<Sucursal> buscarPorId(Long sucursalId);
}
