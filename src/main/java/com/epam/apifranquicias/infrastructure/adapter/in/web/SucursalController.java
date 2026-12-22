package com.epam.apifranquicias.infrastructure.adapter.in.web;

import com.epam.apifranquicias.domain.model.Sucursal;
import com.epam.apifranquicias.domain.port.in.SucursalUseCase;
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
@Tag(name = "Sucursales", description = "Gestión de sucursales asociadas a una franquicia")
public class SucursalController {
    private final SucursalUseCase sucursalUseCase;

    @Operation(summary = "Agregar una nueva sucursal a una franquicia")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Sucursal creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "404", description = "Franquicia no encontrada")
    })
    @PostMapping("/franquicias/{franquiciaId}/sucursales")
    public ResponseEntity<Sucursal> agregarAFranquicia(
            @PathVariable Long franquiciaId,
            @Valid @RequestBody NombreRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(sucursalUseCase.agregarASucursalDeFranquicia(franquiciaId, request.nombre()));
    }

    @Operation(summary = "Actualizar el nombre de una sucursal")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Nombre actualizado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Nombre inválido"),
            @ApiResponse(responseCode = "404", description = "Sucursal no encontrada")
    })
    @PatchMapping("/sucursales/{sucursalId}/nombre")
    public Sucursal actualizarNombre(
            @PathVariable Long sucursalId,
            @Valid @RequestBody NombreRequest request) {
        return sucursalUseCase.actualizarNombre(sucursalId, request.nombre());
    }
}
