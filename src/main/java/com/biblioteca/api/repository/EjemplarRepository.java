package com.biblioteca.api.repository;

import com.biblioteca.api.entity.Ejemplar;
import com.biblioteca.api.entity.EstadoEjemplar;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EjemplarRepository extends JpaRepository<Ejemplar, Long> {

    List<Ejemplar> findByLibroId(Long libroId);
    
    List<Ejemplar> findByLibroIdAndEstado(Long libroId, EstadoEjemplar estado);
    
}
