package com.biblioteca.api.service;

import com.biblioteca.api.entity.Ejemplar;
import com.biblioteca.api.entity.EstadoEjemplar;
import com.biblioteca.api.entity.Libro;
import com.biblioteca.api.repository.EjemplarRepository;
import com.biblioteca.api.repository.LibroRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;


@Service
public class EjemplarService {

private final EjemplarRepository ejemplarRepository;
private final LibroRepository libroRepository;

public EjemplarService(EjemplarRepository ejemplarRepository, LibroRepository libroRepository) {
    this.ejemplarRepository = ejemplarRepository;
    this.libroRepository = libroRepository;
}

public List<Ejemplar> listarTodos() {
    return ejemplarRepository.findAll();
}

public Optional<Ejemplar> buscarPorId(Long id) {
    return ejemplarRepository.findById(id);
}
public Ejemplar crear(Long libroId, Ejemplar ejemplar) {
    Libro libro = libroRepository.findById(libroId)
        .orElseThrow(() -> new RuntimeException("Libro no encontrado con id: " + libroId));

        ejemplar.setLibro(libro);
        ejemplar.setEstado(EstadoEjemplar.DISPONIBLE);

        return ejemplarRepository.save(ejemplar);
}

public void eliminar(Long id) {
    ejemplarRepository.deleteById(id);
}

public List<Ejemplar> listarDisponiblesPorIsbn(String isbn) {
    Libro libro = libroRepository.findByIsbn(isbn)
        .orElseThrow(() -> new RuntimeException("Libro no encontrado con ISBN: " + isbn));

        return ejemplarRepository.findByLibroIdAndEstado(libro.getId(), EstadoEjemplar.DISPONIBLE);
}
}