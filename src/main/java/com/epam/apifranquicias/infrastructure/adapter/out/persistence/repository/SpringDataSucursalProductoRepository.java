package com.epam.apifranquicias.infrastructure.adapter.out.persistence.repository;

import com.epam.apifranquicias.infrastructure.adapter.out.persistence.dto.MayorStockDto;
import com.epam.apifranquicias.infrastructure.adapter.out.persistence.entity.SucursalProductoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SpringDataSucursalProductoRepository extends JpaRepository<SucursalProductoEntity, Long> {
    Optional<SucursalProductoEntity> findBySucursalIdAndProductoId(Long sucursalId, Long productoId);

    void deleteBySucursalIdAndProductoId(Long sucursalId, Long productoId);

    @Query(value = """
            SELECT
                sucursalId,
                sucursalNombre,
                productoId,
                productoNombre,
                stock
            FROM (
                SELECT
                    su.sucursal_id AS sucursalId,
                    su.nombre      AS sucursalNombre,
                    pr.producto_id AS productoId,
                    pr.nombre      AS productoNombre,
                    sp.stock       AS stock,
                    ROW_NUMBER() OVER (
                        PARTITION BY su.sucursal_id
                        ORDER BY sp.stock DESC, pr.producto_id ASC
                    ) AS fila
                FROM       sucursales_productos sp
                INNER JOIN sucursales su ON (sp.sucursal_id = su.sucursal_id)
                INNER JOIN productos pr ON pr.producto_id = sp.producto_id
                WHERE su.franquicia_id = :franquiciaId
            ) final
            WHERE fila = 1
            """, nativeQuery = true)
    List<MayorStockDto> findMayorStockPorSucursal(@Param("franquiciaId") Long franquiciaId);
}
