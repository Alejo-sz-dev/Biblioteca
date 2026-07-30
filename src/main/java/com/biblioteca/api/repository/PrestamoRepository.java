package com.biblioteca.api.repository;

import com.biblioteca.api.entity.Prestamo;
import com.biblioteca.api.entity.EstadoPrestamo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {

    List<Prestamo> findByUsuarioId(Long usuarioId);

    List<Prestamo> findByLibroId(Long libroId);

    List<Prestamo> findByUsuarioIdAndEstadoPrestamo(Long usuarioId, EstadoPrestamo estado);
    
}
