-- ============================================
-- TABLA: FRANQUICIAS
-- ============================================

CREATE TABLE franquicias (
    franquicia_id       BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    nombre              VARCHAR(120) NOT NULL,
    fecha_creacion      DATETIME(6)  NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    fecha_actualizacion DATETIME(6)  NOT NULL DEFAULT CURRENT_TIMESTAMP(6)
                                     ON UPDATE CURRENT_TIMESTAMP(6)
) ENGINE=InnoDB;


-- ============================================
-- TABLA: SUCURSALES
-- ============================================

CREATE TABLE sucursales (
    sucursal_id         BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    franquicia_id       BIGINT       NOT NULL,
    nombre              VARCHAR(120) NOT NULL,
    fecha_creacion      DATETIME(6)  NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    fecha_actualizacion DATETIME(6)  NOT NULL DEFAULT CURRENT_TIMESTAMP(6)
                                     ON UPDATE CURRENT_TIMESTAMP(6),

    CONSTRAINT fk_sucursales_franquicias
        FOREIGN KEY (franquicia_id)
        REFERENCES franquicias(franquicia_id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE

) ENGINE=InnoDB;


-- ============================================
-- TABLA: PRODUCTOS
-- ============================================

CREATE TABLE productos (
    producto_id         BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    nombre              VARCHAR(120) NOT NULL,
    fecha_creacion      DATETIME(6)  NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    fecha_actualizacion DATETIME(6)  NOT NULL DEFAULT CURRENT_TIMESTAMP(6)
                                     ON UPDATE CURRENT_TIMESTAMP(6)

) ENGINE=InnoDB;


-- ============================================
-- TABLA: SUCURSALES_PRODUCTOS
-- ============================================

CREATE TABLE sucursales_productos (
    sucursal_producto_id BIGINT      NOT NULL AUTO_INCREMENT PRIMARY KEY,
    sucursal_id          BIGINT      NOT NULL,
    producto_id          BIGINT      NOT NULL,
    stock                INT         NOT NULL DEFAULT 0,
    fecha_creacion       DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    fecha_actualizacion  DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6)
                                    ON UPDATE CURRENT_TIMESTAMP(6),

    CONSTRAINT fk_sp_sucursales
        FOREIGN KEY (sucursal_id)
        REFERENCES sucursales(sucursal_id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,

    CONSTRAINT fk_sp_productos
        FOREIGN KEY (producto_id)
        REFERENCES productos(producto_id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE

) ENGINE=InnoDB;