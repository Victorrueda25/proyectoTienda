package com.mitienda.dominio.puerto.repositorio;

import com.mitienda.dominio.modelo.Producto;
import java.util.List;

public interface ProductoRepositorio {
    List<Producto> findAll();
    Producto save(Producto producto);
}
