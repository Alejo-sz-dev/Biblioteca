package com.biblioteca.api.controller;

import com.biblioteca.api.entity.Prestamo;
import com.biblioteca.api.service.PrestamoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @GetMapping
    public List<Prestamo> listarTodos() {
        return prestamoService.listarTodos();
    }

    @PostMapping
    public Prestamo registrar(@RequestParam("usuarioId") Long usuarioId,
                              @RequestParam("ejemplarId") Long ejemplarId) {
        return prestamoService.registrar(usuarioId, ejemplarId);
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<Prestamo> listarPorUsuario(@PathVariable("usuarioId") Long usuarioId){
        return prestamoService.listarPorUsuario(usuarioId);
    }

    @GetMapping("/libro/{libroId}")
    public List<Prestamo> listarPorLibro(@PathVariable("libroId") Long libroId){
        return prestamoService.listarPorLibro(libroId);
    }
}
