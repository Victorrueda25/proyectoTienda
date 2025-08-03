package com.mitienda.infraestructura.adaptadores.rest;

import com.mitienda.dominio.modelo.Producto;
import com.mitienda.dominio.puerto.repositorio.ProductoRepositorio;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoControlador {

    private final ProductoRepositorio productoRepositorio;

    public ProductoControlador(ProductoRepositorio productoRepositorio) {
        this.productoRepositorio = productoRepositorio;
    }

    @GetMapping
    public List<Producto> listarProductos() {
        return productoRepositorio.findAll();
    }

    @PostMapping
    public Producto agregarProducto(@RequestBody Producto producto) {
        return productoRepositorio.save(producto);
    }
}
