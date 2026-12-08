package com.proyectofinal.api_proyectofinal.controller;

import com.proyectofinal.api_proyectofinal.model.Producto;
import com.proyectofinal.api_proyectofinal.service.ProductoService;
import com.proyectofinal.api_proyectofinal.dto.ProductoConCategoria;
import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;




@RestController
@RequestMapping("/productos")
//@CrossOrigin(origins = "http://127.0.0.1:5500")

public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    
    @GetMapping
    public ResponseEntity<List<Producto>> listar() {
        return ResponseEntity.ok(productoService.listarTodos()); // 200
    }

     @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<Producto>> listarPorCategoria(@PathVariable String categoria) {
        return ResponseEntity.ok(productoService.listarPorCategoria(categoria)); // 200
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtener(@PathVariable int id) {
        return ResponseEntity.ok(productoService.obtenerPorId(id)); // 200
    }


    @PostMapping
    public ResponseEntity<Producto> crear(@RequestBody Producto p) {
        Producto nuevo = productoService.guardar(p);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo); // 201
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable int id, @RequestBody Producto datos) {
        return ResponseEntity.ok(productoService.actualizar(id, datos)); // 200
    }

     @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build(); // 204
    }


    @GetMapping(params = "nombre")
    public ResponseEntity<List<Producto>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(productoService.buscarPorNombre(nombre));
    }

   
    @GetMapping("/valor-inventario")
    public ResponseEntity<BigDecimal> valorInventario() {
        return ResponseEntity.ok(productoService.calcularValorInventario());
    }


    @GetMapping("/con-categoria")
    public ResponseEntity<List<ProductoConCategoria>> listarConCategoria() {
        return ResponseEntity.ok(productoService.listarConCategoria());
    }

}
