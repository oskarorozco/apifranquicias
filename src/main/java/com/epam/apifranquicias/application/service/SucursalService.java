package com.epam.apifranquicias.application.service;

import com.epam.apifranquicias.domain.exception.RecursoNoEncontradoException;
import com.epam.apifranquicias.domain.model.Sucursal;
import com.epam.apifranquicias.domain.port.in.SucursalUseCase;
import com.epam.apifranquicias.domain.port.out.FranquiciaRepositoryPort;
import com.epam.apifranquicias.domain.port.out.SucursalRepositoryPort;

public class SucursalService implements SucursalUseCase {
    private final FranquiciaRepositoryPort franquiciaPort;
    private final SucursalRepositoryPort sucursalPort;

    public SucursalService(
            FranquiciaRepositoryPort franquiciaPort,
            SucursalRepositoryPort sucursalPort) {
        this.franquiciaPort = franquiciaPort;
        this.sucursalPort = sucursalPort;
    }

    @Override
    public Sucursal agregarASucursalDeFranquicia(Long franquiciaId, String nombre) {
        franquiciaPort.buscarPorId(franquiciaId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Franquicia no encontrada: " + franquiciaId));
        return sucursalPort.guardar(new Sucursal(null, franquiciaId, nombre.trim(), null, null));
    }

    @Override
    public Sucursal actualizarNombre(Long sucursalId, String nuevoNombre) {
        Sucursal actual = sucursalPort.buscarPorId(sucursalId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Sucursal no encontrada: " + sucursalId));
        return sucursalPort.guardar(actual.actualizarNombre(nuevoNombre));
    }
}
