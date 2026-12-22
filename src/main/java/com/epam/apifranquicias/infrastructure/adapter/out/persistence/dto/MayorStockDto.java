package com.epam.apifranquicias.infrastructure.adapter.out.persistence.dto;

public interface MayorStockDto {
    Long getSucursalId();
    String getSucursalNombre();
    Long getProductoId();
    String getProductoNombre();
    Integer getStock();
}
