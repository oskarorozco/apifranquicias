package com.epam.apifranquicias.infrastructure.adapter.out.persistence.adapter;

import com.epam.apifranquicias.domain.model.Producto;
import com.epam.apifranquicias.domain.port.out.ProductoRepositoryPort;
import com.epam.apifranquicias.infrastructure.adapter.out.persistence.entity.ProductoEntity;
import com.epam.apifranquicias.infrastructure.adapter.out.persistence.repository.SpringDataProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ProductoPersistenceAdapter implements ProductoRepositoryPort {
    private final SpringDataProductoRepository productoRepo;

    @Override
    @Transactional
    public Producto guardar(Producto producto) {
        ProductoEntity saved = productoRepo.save(toEntity(producto));
        return toDomain(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Producto> buscarPorId(Long productoId) {
        return productoRepo.findById(productoId).map(this::toDomain);
    }

    private ProductoEntity toEntity(Producto domain) {
        return ProductoEntity.builder()
                .productoId(domain.productoId())
                .nombre(domain.nombre())
                .build();
    }

    private Producto toDomain(ProductoEntity entity) {
        return new Producto(
                entity.getProductoId(),
                entity.getNombre(),
                entity.getFechaCreacion(),
                entity.getFechaActualizacion());
    }
}
