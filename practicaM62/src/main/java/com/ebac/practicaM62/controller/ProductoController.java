package com.ebac.practicaM62.controller;

import com.ebac.practicaM62.dto.Producto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class ProductoController {

    @GetMapping("/productos")
    public List<Producto> obtenerProducto(){
        return List.of(new Producto());
    }

    @GetMapping("/productos/{id}")
    public Producto obtenerProductoPorId(@PathVariable Long id){
        System.out.println("Producto buscado: " + id);
        return new Producto();
    }

    @PostMapping("/productos")
    public ResponseEntity<Producto> crearProducto(@RequestBody Producto producto){
        System.out.println("Producto registrado: " + producto);
        return ResponseEntity.ok(producto);
    }

    @PutMapping("/productos/{id}")
    public ResponseEntity<Producto> actualizarProducto(@PathVariable Long id, @RequestBody Producto productoActualizado){
        System.out.println("Id de producto recibido: " + id);
        System.out.println("Producto actualizado: " + productoActualizado);
        return ResponseEntity.ok(new Producto());
    }

    @DeleteMapping("/productos/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id){
        System.out.println("Producto eliminado: " + id);
        return ResponseEntity.noContent().build();
    }
}
