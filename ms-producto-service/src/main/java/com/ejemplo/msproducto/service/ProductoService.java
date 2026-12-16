package com.ejemplo.msproducto.service;
import com.ejemplo.msproducto.entity.Producto;
import java.util.List;
import java.util.Optional;
public interface ProductoService {
    List<Producto> listar(); Optional<Producto> buscarPorId(Integer id); Producto guardar(Producto producto); Optional<Producto> actualizar(Integer id, Producto producto); boolean eliminar(Integer id);
}
