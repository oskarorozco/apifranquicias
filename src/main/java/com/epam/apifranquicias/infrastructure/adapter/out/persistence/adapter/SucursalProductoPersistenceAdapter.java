package com.epam.apifranquicias.infrastructure.adapter.out.persistence.adapter;

import com.epam.apifranquicias.domain.model.SucursalProducto;
import com.epam.apifranquicias.domain.port.out.SucursalProductoRepositoryPort;
import com.epam.apifranquicias.infrastructure.adapter.out.persistence.entity.SucursalProductoEntity;
import com.epam.apifranquicias.infrastructure.adapter.out.persistence.repository.SpringDataSucursalProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class SucursalProductoPersistenceAdapter implements SucursalProductoRepositoryPort {
    private final SpringDataSucursalProductoRepository sucursalProductoRepo;

    @Override
    @Transactional
    public SucursalProducto guardar(SucursalProducto sp) {
        SucursalProductoEntity saved = sucursalProductoRepo.save(toEntity(sp));
        return toDomain(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SucursalProducto> buscarPorSucursalYProducto(Long sucursalId, Long productoId) {
        return sucursalProductoRepo.findBySucursalIdAndProductoId(sucursalId, productoId)
                .map(this::toDomain);
    }

    @Override
    @Transactional
    public void eliminarPorSucursalYProducto(Long sucursalId, Long productoId) {
        sucursalProductoRepo.deleteBySucursalIdAndProductoId(sucursalId, productoId);
    }

    private SucursalProductoEntity toEntity(SucursalProducto domain) {
        return SucursalProductoEntity.builder()
                .sucursalProductoId(domain.sucursalProductoId())
                .sucursalId(domain.sucursalId())
                .productoId(domain.productoId())
                .stock(domain.stock())
                .build();
    }

    private SucursalProducto toDomain(SucursalProductoEntity entity) {
        return new SucursalProducto(
                entity.getSucursalProductoId(),
                entity.getSucursalId(),
                entity.getProductoId(),
                entity.getStock(),
                entity.getFechaCreacion(),
                entity.getFechaActualizacion());
    }
}
