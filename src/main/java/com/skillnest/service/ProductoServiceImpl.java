package com.skillnest.service;

import com.skillnest.exception.ResourceNotFoundException;
import com.skillnest.model.Producto;
import com.skillnest.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository repo;

    public ProductoServiceImpl(ProductoRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Producto> listarTodos() {
        return repo.findAll();
    }

    @Override
    public Producto buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto ID " + id + " no encontrado"));
    }

    @Override
    public Producto guardar(Producto producto) {
        return repo.save(producto);
    }

    @Override
    public Producto actualizar(Long id, Producto producto) {
        Producto existente = buscarPorId(id);
        existente.setNombre(producto.getNombre());
        existente.setDescripcion(producto.getDescripcion());
        existente.setPrecio(producto.getPrecio());
        existente.setStockDisponible(producto.getStockDisponible());
        return repo.save(existente);
    }

    @Override
    public void eliminar(Long id) {
        Producto existente = buscarPorId(id);
        repo.delete(existente);
    }
}
