package com.epam.apifranquicias.infrastructure.adapter.out.persistence.adapter;

import com.epam.apifranquicias.domain.model.Sucursal;
import com.epam.apifranquicias.domain.port.out.SucursalRepositoryPort;
import com.epam.apifranquicias.infrastructure.adapter.out.persistence.entity.SucursalEntity;
import com.epam.apifranquicias.infrastructure.adapter.out.persistence.repository.SpringDataSucursalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class SucursalPersistenceAdapter implements SucursalRepositoryPort {
    private final SpringDataSucursalRepository sucursalRepo;

    @Override
    @Transactional
    public Sucursal guardar(Sucursal sucursal) {
        SucursalEntity saved = sucursalRepo.save(toEntity(sucursal));
        return toDomain(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Sucursal> buscarPorId(Long sucursalId) {
        return sucursalRepo.findById(sucursalId).map(this::toDomain);
    }

    private SucursalEntity toEntity(Sucursal domain) {
        return SucursalEntity.builder()
                .sucursalId(domain.sucursalId())
                .franquiciaId(domain.franquiciaId())
                .nombre(domain.nombre())
                .build();
    }

    private Sucursal toDomain(SucursalEntity entity) {
        return new Sucursal(
                entity.getSucursalId(),
                entity.getFranquiciaId(),
                entity.getNombre(),
                entity.getFechaCreacion(),
                entity.getFechaActualizacion());
    }
}
