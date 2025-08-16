package com.ejemplo.productos.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ejemplo.productos.exception.NotFoundException;
import com.ejemplo.productos.model.Producto;
import com.ejemplo.productos.repository.ProductoRepository;
import com.ejemplo.productos.service.ProductoService;

@Service
@Transactional
public class ProductoServicelmpl implements ProductoService {

    private final ProductoRepository repo;

    // Inyección por constructor (recomendada)
    public ProductoServicelmpl(ProductoRepository repo) {
        this.repo = repo;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Producto> listarTodos() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Producto> buscarPorId(Long id) {
        return repo.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Producto> buscarPorNombre(String texto) {
        return repo.findByNombreContainingIgnoreCase(texto == null ? "" : texto.trim());
    }

    @Override
    public Producto crear(Producto p) {
        return repo.save(p);
    }

    @Override
    public Producto actualizar(Long id, Producto p) {
        Producto existente = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Producto id=" + id + " no encontrado"));

        existente.setNombre(p.getNombre());
        existente.setPrecio(p.getPrecio());
        existente.setStock(p.getStock());

        return repo.save(existente);
    }

    @Override
    public void eliminar(Long id) {
        if (!repo.existsById(id)) {
            throw new NotFoundException("Producto id=" + id + " no encontrado");
        }
        repo.deleteById(id);
    }
}
