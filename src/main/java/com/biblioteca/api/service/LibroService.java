package com.biblioteca.api.service;

import com.biblioteca.api.entity.Libro;
import com.biblioteca.api.repository.LibroRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;


@Service
public class LibroService {

    private final LibroRepository libroRepository;

    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    public List<Libro> litarTodos() {
        return libroRepository.findAll();
    }

    public Optional<Libro> buscarPorId(Long id) {
        return libroRepository.findById(id);
    }

    public Libro crear(Libro libro) {
        return libroRepository.save(libro);
    }
    
    public Libro actualizar(Long id, Libro datosNuevos) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado con id: " + id));
        libro.setTitulo(datosNuevos.getTitulo());
        libro.setIsbn(datosNuevos.getIsbn());
        libro.setEdicion(datosNuevos.getEdicion());
        libro.setFechaPublicacion(datosNuevos.getFechaPublicacion());
        libro.setAutor(datosNuevos.getAutor());

        return libroRepository.save(libro);
    }

    public void eliminar(Long id) {
        libroRepository.deleteById(id);
    }
}
