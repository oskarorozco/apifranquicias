package com.epam.apifranquicias.application.service;

import com.epam.apifranquicias.domain.exception.RecursoNoEncontradoException;
import com.epam.apifranquicias.domain.model.Franquicia;
import com.epam.apifranquicias.domain.model.ProductoMayorStock;
import com.epam.apifranquicias.domain.port.in.FranquiciaUseCase;
import com.epam.apifranquicias.domain.port.out.FranquiciaRepositoryPort;

import java.util.List;

public class FranquiciaService implements FranquiciaUseCase {
    private final FranquiciaRepositoryPort franquiciaPort;

    public FranquiciaService(FranquiciaRepositoryPort franquiciaPort) {
        this.franquiciaPort = franquiciaPort;
    }

    @Override
    public Franquicia crear(String nombre) {
        return franquiciaPort.guardar(new Franquicia(null, nombre.trim(), null, null));
    }

    @Override
    public Franquicia actualizarNombre(Long franquiciaId, String nuevoNombre) {
        Franquicia actual = franquiciaPort.buscarPorId(franquiciaId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Franquicia no encontrada: " + franquiciaId));
        return franquiciaPort.guardar(actual.actualizarNombre(nuevoNombre));
    }

    @Override
    public List<ProductoMayorStock> obtenerProductoMayorStockPorSucursal(Long franquiciaId) {
        franquiciaPort.buscarPorId(franquiciaId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Franquicia no encontrada: " + franquiciaId));
        return franquiciaPort.buscarMayorStockPorSucursal(franquiciaId);
    }
}
