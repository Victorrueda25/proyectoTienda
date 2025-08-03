package com.mitienda.infraestructura.configuracion.persistencia.repositorio;

import com.mitienda.infraestructura.persistencia.entidad.ProductoEntidad;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaProductoRepositorio extends JpaRepository<ProductoEntidad, Long> {
}
