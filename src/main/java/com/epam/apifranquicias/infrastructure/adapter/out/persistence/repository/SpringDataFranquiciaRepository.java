package com.epam.apifranquicias.infrastructure.adapter.out.persistence.repository;

import com.epam.apifranquicias.infrastructure.adapter.out.persistence.entity.FranquiciaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataFranquiciaRepository extends JpaRepository<FranquiciaEntity, Long> {
}
