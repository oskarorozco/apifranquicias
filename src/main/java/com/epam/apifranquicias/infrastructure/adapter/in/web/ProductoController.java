package com.epam.apifranquicias.infrastructure.adapter.in.web;

import com.epam.apifranquicias.domain.exception.ReglaNegocioException;
import com.epam.apifranquicias.domain.model.Producto;
import com.epam.apifranquicias.domain.model.SucursalProducto;
import com.epam.apifranquicias.domain.port.in.ProductoUseCase;
import com.epam.apifranquicias.infrastructure.adapter.in.web.dto.ActualizarStockRequest;
import com.epam.apifranquicias.infrastructure.adapter.in.web.dto.AgregarProductoSucursalRequest;
import com.epam.apifranquicias.infrastructure.adapter.in.web.dto.NombreRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
@Tag(name = "Productos e Inventario", description = "Gestión de productos y stock por sucursal")
public class ProductoController {
    private final ProductoUseCase productoUseCase;

    @Operation(summary = "Agregar un producto nuevo o existente a una sucursal con su stock inicial")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Producto agregado a la sucursal"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o producto ya asignado a la sucursal"),
            @ApiResponse(responseCode = "404", description = "Sucursal o producto no encontrado")
    })
    @PostMapping("/sucursales/{sucursalId}/productos")
    public ResponseEntity<SucursalProducto> agregarASucursal(
            @PathVariable Long sucursalId,
            @Valid @RequestBody AgregarProductoSucursalRequest request) {
        if (request.productoId() == null && (request.nombre() == null || request.nombre().isBlank())) {
            throw new ReglaNegocioException("Debes enviar productoId o nombre para agregar el producto.");
        }
        SucursalProducto creado = productoUseCase.agregarProductoASucursal(
                sucursalId,
                request.productoId(),
                request.nombre(),
                request.stock());
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @Operation(summary = "Eliminar un producto del inventario de una sucursal")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Producto eliminado de la sucursal"),
            @ApiResponse(responseCode = "404", description = "Relación sucursal-producto no encontrada")
    })
    @DeleteMapping("/sucursales/{sucursalId}/productos/{productoId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarDeSucursal(
            @PathVariable Long sucursalId,
            @PathVariable Long productoId) {
        productoUseCase.eliminarProductoDeSucursal(sucursalId, productoId);
    }

    @Operation(summary = "Modificar el stock de un producto en una sucursal")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Stock actualizado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Valor de stock inválido"),
            @ApiResponse(responseCode = "404", description = "Relación sucursal-producto no encontrada")
    })
    @PatchMapping("/sucursales/{sucursalId}/productos/{productoId}/stock")
    public SucursalProducto modificarStock(
            @PathVariable Long sucursalId,
            @PathVariable Long productoId,
            @Valid @RequestBody ActualizarStockRequest request) {
        return productoUseCase.modificarStock(sucursalId, productoId, request.stock());
    }

    @Operation(summary = "Actualizar el nombre de un producto")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Nombre actualizado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Nombre inválido"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @PatchMapping("/productos/{productoId}/nombre")
    public Producto actualizarNombre(
            @PathVariable Long productoId,
            @Valid @RequestBody NombreRequest request) {
        return productoUseCase.actualizarNombre(productoId, request.nombre());
    }
}
