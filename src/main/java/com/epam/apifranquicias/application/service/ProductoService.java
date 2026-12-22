package com.epam.apifranquicias.application.service;

import com.epam.apifranquicias.domain.exception.RecursoNoEncontradoException;
import com.epam.apifranquicias.domain.exception.ReglaNegocioException;
import com.epam.apifranquicias.domain.model.Producto;
import com.epam.apifranquicias.domain.model.SucursalProducto;
import com.epam.apifranquicias.domain.port.in.ProductoUseCase;
import com.epam.apifranquicias.domain.port.out.ProductoRepositoryPort;
import com.epam.apifranquicias.domain.port.out.SucursalProductoRepositoryPort;
import com.epam.apifranquicias.domain.port.out.SucursalRepositoryPort;

public class ProductoService implements ProductoUseCase {
    private final SucursalRepositoryPort sucursalPort;
    private final ProductoRepositoryPort productoPort;
    private final SucursalProductoRepositoryPort sucursalProductoPort;

    public ProductoService(
            SucursalRepositoryPort sucursalPort,
            ProductoRepositoryPort productoPort,
            SucursalProductoRepositoryPort sucursalProductoPort) {
        this.sucursalPort = sucursalPort;
        this.productoPort = productoPort;
        this.sucursalProductoPort = sucursalProductoPort;
    }

    @Override
    public SucursalProducto agregarProductoASucursal(
            Long sucursalId, Long productoIdExistente, String nombreProducto, int stockInicial) {
        if (stockInicial < 0) {
            throw new ReglaNegocioException("El stock inicial no puede ser negativo.");
        }
        sucursalPort.buscarPorId(sucursalId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Sucursal no encontrada: " + sucursalId));

        Producto producto = (productoIdExistente != null)
                ? productoPort.buscarPorId(productoIdExistente)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado: " + productoIdExistente))
                : productoPort.guardar(new Producto(null, nombreProducto.trim(), null, null));

        if (sucursalProductoPort.buscarPorSucursalYProducto(sucursalId, producto.productoId()).isPresent()) {
            throw new ReglaNegocioException("El producto ya está asignado a esta sucursal.");
        }
        return sucursalProductoPort.guardar(
                new SucursalProducto(null, sucursalId, producto.productoId(), stockInicial, null, null));
    }

    @Override
    public void eliminarProductoDeSucursal(Long sucursalId, Long productoId) {
        sucursalProductoPort.buscarPorSucursalYProducto(sucursalId, productoId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Relación sucursal-producto no encontrada."));
        sucursalProductoPort.eliminarPorSucursalYProducto(sucursalId, productoId);
    }

    @Override
    public SucursalProducto modificarStock(Long sucursalId, Long productoId, int nuevoStock) {
        if (nuevoStock < 0) {
            throw new ReglaNegocioException("El stock no puede ser negativo.");
        }
        SucursalProducto actual = sucursalProductoPort.buscarPorSucursalYProducto(sucursalId, productoId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Relación sucursal-producto no encontrada."));
        return sucursalProductoPort.guardar(new SucursalProducto(
                actual.sucursalProductoId(),
                actual.sucursalId(),
                actual.productoId(),
                nuevoStock,
                actual.fechaCreacion(),
                actual.fechaActualizacion()));
    }

    @Override
    public Producto actualizarNombre(Long productoId, String nuevoNombre) {
        Producto actual = productoPort.buscarPorId(productoId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado: " + productoId));
        return productoPort.guardar(actual.actualizarNombre(nuevoNombre));
    }
}
