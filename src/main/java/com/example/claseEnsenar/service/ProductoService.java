package com.example.claseEnsenar.service;

import com.example.claseEnsenar.model.Producto;
import com.example.claseEnsenar.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public List<Producto> listarProductos() {
        try {
            return productoRepository.findAll();
        } catch (Exception e) {
            throw new RuntimeException("Error al listar productos: " + e.getMessage(), e);
        }
    }

    public Producto obtenerProductoId(Long id) {
        try {
            if (id == null || id <= 0) throw new IllegalArgumentException("El id no puede ser nulo o negativo");
            return productoRepository.findById(id).orElse(null);
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Error al obtener el producto por ID: " + e.getMessage(), e);
        }
    }

    public Producto guardarProducto(Producto producto) {
        try {
            validarProducto(producto);
            return productoRepository.save(producto);
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Error al guardar el producto: " + e.getMessage(), e);
        }
    }

    public Producto actualizarProducto(Long id, Producto productoDetalles) {
        try {
            if (id == null || id <= 0) throw new IllegalArgumentException("El id no puede ser nulo o negativo");
            Producto existente = productoRepository.findById(id).orElse(null);
            if (existente == null) return null;

            validarProducto(productoDetalles);

            existente.setNombreProducto(productoDetalles.getNombreProducto());
            existente.setDescripcionProducto(productoDetalles.getDescripcionProducto());
            existente.setStockProducto(productoDetalles.getStockProducto());
            existente.setPrecioProducto(productoDetalles.getPrecioProducto());

            return productoRepository.save(existente);
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar el producto: " + e.getMessage(), e);
        }
    }

    public boolean eliminarProducto(Long id) {
        try {
            if (id == null || id <= 0) throw new IllegalArgumentException("El id no puede ser nulo o negativo");
            if (!productoRepository.existsById(id)) return false;
            productoRepository.deleteById(id);
            return true;
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar el producto: " + e.getMessage(), e);
        }
    }

    private void validarProducto(Producto producto) {
        if (producto.getNombreProducto() == null || producto.getNombreProducto().isBlank())
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío");
        if (producto.getPrecioProducto() == null || producto.getPrecioProducto() <= 0)
            throw new IllegalArgumentException("El precio debe ser mayor a 0");
        if (producto.getStockProducto() == null || producto.getStockProducto() < 0)
            throw new IllegalArgumentException("El stock no puede ser negativo");
    }
}
