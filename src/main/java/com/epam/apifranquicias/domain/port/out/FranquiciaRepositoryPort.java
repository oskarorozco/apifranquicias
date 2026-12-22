package com.epam.apifranquicias.domain.port.out;

import com.epam.apifranquicias.domain.model.Franquicia;
import com.epam.apifranquicias.domain.model.ProductoMayorStock;

import java.util.List;
import java.util.Optional;

public interface FranquiciaRepositoryPort {
    Franquicia guardar(Franquicia franquicia);
    Optional<Franquicia> buscarPorId(Long franquiciaId);
    List<ProductoMayorStock> buscarMayorStockPorSucursal(Long franquiciaId);
}
