package com.epam.apifranquicias.infrastructure.adapter.in.web;

import com.epam.apifranquicias.domain.model.Franquicia;
import com.epam.apifranquicias.domain.model.ProductoMayorStock;
import com.epam.apifranquicias.domain.port.in.FranquiciaUseCase;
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

import java.util.List;

@RestController
@RequestMapping("/api/v1/franquicias")
@RequiredArgsConstructor
@Tag(name = "Franquicias", description = "Operaciones sobre franquicias y reportes de inventario")
public class FranquiciaController {
    private final FranquiciaUseCase franquiciaUseCase;

    @Operation(summary = "Crear una nueva franquicia")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Franquicia creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    @PostMapping
    public ResponseEntity<Franquicia> crear(@Valid @RequestBody NombreRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(franquiciaUseCase.crear(request.nombre()));
    }

    @Operation(summary = "Actualizar el nombre de una franquicia")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Nombre actualizado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Nombre inválido"),
            @ApiResponse(responseCode = "404", description = "Franquicia no encontrada")
    })
    @PatchMapping("/{franquiciaId}/nombre")
    public Franquicia actualizarNombre(
            @PathVariable Long franquiciaId,
            @Valid @RequestBody NombreRequest request) {
        return franquiciaUseCase.actualizarNombre(franquiciaId, request.nombre());
    }

    @Operation(summary = "Obtener el producto con más stock por cada sucursal de una franquicia")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Listado generado correctamente"),
            @ApiResponse(responseCode = "404", description = "Franquicia no encontrada")
    })
    @GetMapping("/{franquiciaId}/productos-mayor-stock")
    public List<ProductoMayorStock> obtenerMayorStock(@PathVariable Long franquiciaId) {
        return franquiciaUseCase.obtenerProductoMayorStockPorSucursal(franquiciaId);
    }
}
