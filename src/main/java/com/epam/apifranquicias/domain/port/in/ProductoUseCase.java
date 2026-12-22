package com.epam.apifranquicias.domain.port.in;

import com.epam.apifranquicias.domain.model.Producto;
import com.epam.apifranquicias.domain.model.SucursalProducto;

public interface ProductoUseCase {
    SucursalProducto agregarProductoASucursal(Long sucursalId, Long productoIdExistente, String nombreProducto, int stockInicial);
    void eliminarProductoDeSucursal(Long sucursalId, Long productoId);
    SucursalProducto modificarStock(Long sucursalId, Long productoId, int nuevoStock);
    Producto actualizarNombre(Long productoId, String nuevoNombre);
}
