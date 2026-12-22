package com.epam.apifranquicias.infrastructure.config;

import com.epam.apifranquicias.application.service.FranquiciaService;
import com.epam.apifranquicias.application.service.ProductoService;
import com.epam.apifranquicias.application.service.SucursalService;
import com.epam.apifranquicias.domain.port.in.FranquiciaUseCase;
import com.epam.apifranquicias.domain.port.in.ProductoUseCase;
import com.epam.apifranquicias.domain.port.in.SucursalUseCase;
import com.epam.apifranquicias.domain.port.out.FranquiciaRepositoryPort;
import com.epam.apifranquicias.domain.port.out.ProductoRepositoryPort;
import com.epam.apifranquicias.domain.port.out.SucursalProductoRepositoryPort;
import com.epam.apifranquicias.domain.port.out.SucursalRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {
    @Bean
    public FranquiciaUseCase franquiciaUseCase(FranquiciaRepositoryPort franquiciaPort) {
        return new FranquiciaService(franquiciaPort);
    }

    @Bean
    public SucursalUseCase sucursalUseCase(
            FranquiciaRepositoryPort franquiciaPort,
            SucursalRepositoryPort sucursalPort) {
        return new SucursalService(franquiciaPort, sucursalPort);
    }

    @Bean
    public ProductoUseCase productoUseCase(
            SucursalRepositoryPort sucursalPort,
            ProductoRepositoryPort productoPort,
            SucursalProductoRepositoryPort sucursalProductoPort) {
        return new ProductoService(sucursalPort, productoPort, sucursalProductoPort);
    }
}
