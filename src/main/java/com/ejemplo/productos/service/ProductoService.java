package com.ejemplo.productos.service;


import com.ejemplo.productos.model.Producto;
import java.util.List;
import java.util.Optional;

public interface ProductoService {

    // Listar todos los productos
    List<Producto> listarTodos();

    // Buscar producto por ID
    Optional<Producto> buscarPorId(Long id);

    // Buscar productos por coincidencia de nombre
    List<Producto> buscarPorNombre(String texto);

    // Crear un nuevo producto
    Producto crear(Producto p);

    // Actualizar un producto existente
    Producto actualizar(Long id, Producto p);

    // Eliminar un producto por ID
    void eliminar(Long id);
}
