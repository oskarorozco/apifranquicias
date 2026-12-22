package com.epam.apifranquicias.infrastructure.adapter.out.persistence.repository;

import com.epam.apifranquicias.infrastructure.adapter.out.persistence.entity.SucursalEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataSucursalRepository extends JpaRepository<SucursalEntity, Long> {
}
