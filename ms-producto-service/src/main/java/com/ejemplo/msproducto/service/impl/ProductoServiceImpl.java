package com.ejemplo.msproducto.service.impl;

import com.ejemplo.msproducto.entity.Producto;
import com.ejemplo.msproducto.feign.CategoriaFeign;
import com.ejemplo.msproducto.repository.ProductoRepository;
import com.ejemplo.msproducto.service.ProductoService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {
    private final ProductoRepository repository;
    private final CategoriaFeign categoriaFeign;
    public ProductoServiceImpl(ProductoRepository repository, CategoriaFeign categoriaFeign) { this.repository = repository; this.categoriaFeign = categoriaFeign; }
    @Override public List<Producto> listar() { List<Producto> productos = repository.findAll(); productos.forEach(this::conCategoria); return productos; }
    @Override public Optional<Producto> buscarPorId(Integer id) { return repository.findById(id).map(this::conCategoria); }
    @Override public Producto guardar(Producto producto) { return repository.save(producto); }
    @Override public Optional<Producto> actualizar(Integer id, Producto datos) { return repository.findById(id).map(p -> { p.setNombre(datos.getNombre()); p.setPrecio(datos.getPrecio()); p.setCategoriaId(datos.getCategoriaId()); return repository.save(p); }); }
    @Override public boolean eliminar(Integer id) { if (!repository.existsById(id)) return false; repository.deleteById(id); return true; }
    private Producto conCategoria(Producto producto) { producto.setCategoria(categoriaFeign.buscarPorId(producto.getCategoriaId())); return producto; }
}
