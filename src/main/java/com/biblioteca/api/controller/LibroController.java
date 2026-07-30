package com.biblioteca.api.controller;

import com.biblioteca.api.entity.Libro;
import com.biblioteca.api.service.LibroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/libros")
public class LibroController {

private final LibroService libroService;

public LibroController(LibroService libroService) {
    this.libroService = libroService;
}

@GetMapping
public List<Libro> listarTodos() {
    return libroService.litarTodos();
}

@GetMapping("/{id}")
public ResponseEntity<Libro> buscarPorId(@PathVariable Long id) {
    return libroService.buscarPorId(id)
        .map(libro -> ResponseEntity.ok(libro))
        .orElse(ResponseEntity.notFound().build());

}

@PostMapping
public Libro crear(@RequestBody Libro libro) {
    return libroService.crear(libro);
}

@PutMapping("/{id}")
public Libro actuallizar(@PathVariable Long id, @RequestBody Libro libro) {
    return libroService.actualizar(id, libro);
}

@DeleteMapping("/{id}")
public ResponseEntity<Void> eliminar(@PathVariable Long id) {
    libroService.eliminar(id);
    return ResponseEntity.notFound().build();
}

}


