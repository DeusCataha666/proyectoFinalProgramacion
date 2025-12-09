package com.urbanclass.service;

import com.urbanclass.model.Producto;
import com.urbanclass.repository.ProductoRepository;
import com.urbanclass.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository repo;

    public ProductoService(ProductoRepository repo) {
        this.repo = repo;
    }

    public List<Producto> listar() { return repo.findAll(); }

    public Producto crear(Producto p) { return repo.save(p); }

    public Producto actualizar(int codigo, Producto updated) {
        Producto p = repo.findById(codigo).orElseThrow(() ->
                new ResourceNotFoundException("Producto no encontrado: " + codigo));
        p.setNombre(updated.getNombre());
        p.setCategoria(updated.getCategoria());
        p.setTalla(updated.getTalla());
        p.setPrecio(updated.getPrecio());
        return repo.save(p);
    }

    public void eliminar(int codigo) {
        if (!repo.existsById(codigo)) throw new ResourceNotFoundException("Producto no encontrado: " + codigo);
        repo.deleteById(codigo);
    }

    public Producto buscar(int codigo) {
        return repo.findById(codigo).orElseThrow(() ->
                new ResourceNotFoundException("Producto no encontrado: " + codigo));
    }

    public List<Producto> buscarPorCategoria(String categoria) {
        return repo.findByCategoriaIgnoreCase(categoria);
    }

    public List<Producto> buscarPorNombre(String nombre) {
        return repo.findByNombreContainingIgnoreCase(nombre);
    }
}

