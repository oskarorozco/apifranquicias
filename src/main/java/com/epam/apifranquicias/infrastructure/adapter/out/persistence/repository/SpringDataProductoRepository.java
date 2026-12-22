package com.epam.apifranquicias.infrastructure.adapter.out.persistence.repository;

import com.epam.apifranquicias.infrastructure.adapter.out.persistence.entity.ProductoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataProductoRepository extends JpaRepository<ProductoEntity, Long> {
}
