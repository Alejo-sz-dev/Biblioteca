package com.biblioteca.api.controller;

import com.biblioteca.api.entity.Ejemplar;
import com.biblioteca.api.service.EjemplarService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/ejemplares")
public class EjemplarController {
    
    private final EjemplarService ejemplarService;

    public EjemplarController(EjemplarService ejemplarService) {
        this.ejemplarService = ejemplarService;
    }

    @GetMapping
    public List<Ejemplar> listarTodos(){
        return ejemplarService.listarTodos();
    }

    @GetMapping("{id}")
    public ResponseEntity<Ejemplar> buscarPorId(@PathVariable Long id) {
        return ejemplarService.buscarPorId(id)
            .map(ejemplar -> ResponseEntity.ok(ejemplar))
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/libro/{libroId}")
    public Ejemplar crear(@PathVariable Long libroId, @RequestBody Ejemplar ejemplar) {
        return ejemplarService.crear(libroId, ejemplar);
    }
    @DeleteMapping("/{}id")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        ejemplarService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/disponibles")
    public List<Ejemplar> disponiblesPorIsbn(@RequestParam String isbn) {
        return ejemplarService.listarDisponiblesPorIsbn(isbn);
    }
}
