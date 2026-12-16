package com.ejemplo.msproducto.controller;

import com.ejemplo.msproducto.entity.Producto;
import com.ejemplo.msproducto.service.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/producto")
public class ProductoController {
    private final ProductoService service;
    public ProductoController(ProductoService service) { this.service = service; }
    @GetMapping public ResponseEntity<List<Producto>> listar() { return ResponseEntity.ok(service.listar()); }
    @GetMapping("/{id}") public ResponseEntity<Producto> buscar(@PathVariable Integer id) { return service.buscarPorId(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build()); }
    @PostMapping public ResponseEntity<Producto> guardar(@RequestBody Producto producto) { Producto guardado = service.guardar(producto); return ResponseEntity.created(URI.create("/producto/" + guardado.getId())).body(guardado); }
    @PutMapping("/{id}") public ResponseEntity<Producto> actualizar(@PathVariable Integer id, @RequestBody Producto producto) { return service.actualizar(id, producto).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build()); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Integer id) { return service.eliminar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build(); }
}
