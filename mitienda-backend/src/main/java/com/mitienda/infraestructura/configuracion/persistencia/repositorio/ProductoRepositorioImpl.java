package com.mitienda.infraestructura.configuracion.persistencia.repositorio;

import com.mitienda.dominio.modelo.Producto;
import com.mitienda.dominio.puerto.repositorio.ProductoRepositorio;
import com.mitienda.infraestructura.persistencia.mapeador.ProductoMapeador;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class ProductoRepositorioImpl implements ProductoRepositorio {

    private final JpaProductoRepositorio jpaRepo;

    public ProductoRepositorioImpl(JpaProductoRepositorio jpaRepo) {
        this.jpaRepo = jpaRepo;
    }

    @Override
    public List<Producto> findAll() {
        return jpaRepo.findAll()
                .stream()
                .map(ProductoMapeador::aDominio)
                .collect(Collectors.toList());
    }

    @Override
    public Producto save(Producto producto) {
        var entidad = ProductoMapeador.aEntidad(producto);
        var guardado = jpaRepo.save(entidad);
        return ProductoMapeador.aDominio(guardado);
    }
}
