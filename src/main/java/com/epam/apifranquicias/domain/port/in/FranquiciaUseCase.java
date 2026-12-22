package com.epam.apifranquicias.domain.port.in;

import com.epam.apifranquicias.domain.model.Franquicia;
import com.epam.apifranquicias.domain.model.ProductoMayorStock;

import java.util.List;

public interface FranquiciaUseCase {
    Franquicia crear(String nombre);
    Franquicia actualizarNombre(Long franquiciaId, String nuevoNombre);
    List<ProductoMayorStock> obtenerProductoMayorStockPorSucursal(Long franquiciaId);
}
