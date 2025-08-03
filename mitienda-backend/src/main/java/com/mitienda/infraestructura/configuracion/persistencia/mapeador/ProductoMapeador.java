package com.mitienda.infraestructura.persistencia.mapeador;

import com.mitienda.dominio.modelo.Producto;
import com.mitienda.infraestructura.persistencia.entidad.ProductoEntidad;

public class ProductoMapeador {

    public static Producto aDominio(ProductoEntidad entidad) {
        return new Producto(
                entidad.getId(),
                entidad.getNombre(),
                entidad.getPrecio(),
                entidad.getStock()
        );
    }

    public static ProductoEntidad aEntidad(Producto producto) {
        ProductoEntidad entidad = new ProductoEntidad();
        entidad.setId(producto.getId());
        entidad.setNombre(producto.getNombre());
        entidad.setPrecio(producto.getPrecio());
        entidad.setStock(producto.getStock());
        return entidad;
    }
}
