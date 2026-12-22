package com.epam.apifranquicias.infrastructure.adapter.out.persistence.adapter;

import com.epam.apifranquicias.domain.model.Franquicia;
import com.epam.apifranquicias.domain.model.ProductoMayorStock;
import com.epam.apifranquicias.domain.port.out.FranquiciaRepositoryPort;
import com.epam.apifranquicias.infrastructure.adapter.out.persistence.dto.MayorStockDto;
import com.epam.apifranquicias.infrastructure.adapter.out.persistence.entity.FranquiciaEntity;
import com.epam.apifranquicias.infrastructure.adapter.out.persistence.repository.SpringDataFranquiciaRepository;
import com.epam.apifranquicias.infrastructure.adapter.out.persistence.repository.SpringDataSucursalProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class FranquiciaPersistenceAdapter implements FranquiciaRepositoryPort {
    private final SpringDataFranquiciaRepository franquiciaRepo;
    private final SpringDataSucursalProductoRepository sucursalProductoRepo;

    @Override
    @Transactional
    public Franquicia guardar(Franquicia franquicia) {
        FranquiciaEntity saved = franquiciaRepo.save(toEntity(franquicia));
        return toDomain(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Franquicia> buscarPorId(Long franquiciaId) {
        return franquiciaRepo.findById(franquiciaId).map(this::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoMayorStock> buscarMayorStockPorSucursal(Long franquiciaId) {
        return sucursalProductoRepo.findMayorStockPorSucursal(franquiciaId).stream()
                .map(this::toDomain)
                .toList();
    }

    private FranquiciaEntity toEntity(Franquicia domain) {
        return FranquiciaEntity.builder()
                .franquiciaId(domain.franquiciaId())
                .nombre(domain.nombre())
                .build();
    }

    private Franquicia toDomain(FranquiciaEntity entity) {
        return new Franquicia(
                entity.getFranquiciaId(),
                entity.getNombre(),
                entity.getFechaCreacion(),
                entity.getFechaActualizacion());
    }

    private ProductoMayorStock toDomain(MayorStockDto dto) {
        return new ProductoMayorStock(
                dto.getSucursalId(),
                dto.getSucursalNombre(),
                dto.getProductoId(),
                dto.getProductoNombre(),
                dto.getStock() != null ? dto.getStock() : 0
        );
    }
}
