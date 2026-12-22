package com.epam.apifranquicias.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "sucursales_productos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SucursalProductoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sucursal_producto_id")
    private Long sucursalProductoId;

    @Column(name = "sucursal_id", nullable = false)
    private Long sucursalId;

    @Column(name = "producto_id", nullable = false)
    private Long productoId;

    @Column(name = "stock", nullable = false)
    private Integer stock;

    @Column(name = "fecha_creacion", nullable = false, insertable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_actualizacion", nullable = false, insertable = false, updatable = false)
    private LocalDateTime fechaActualizacion;
}
