package com.epam.apifranquicias.domain.port.in;

import com.epam.apifranquicias.domain.model.Sucursal;

public interface SucursalUseCase {
    Sucursal agregarASucursalDeFranquicia(Long franquiciaId, String nombre);
    Sucursal actualizarNombre(Long sucursalId, String nuevoNombre);
}
