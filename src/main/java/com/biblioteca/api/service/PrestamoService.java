package com.biblioteca.api.service;

import com.biblioteca.api.entity.Prestamo;
import com.biblioteca.api.entity.EstadoPrestamo;
import com.biblioteca.api.entity.Usuario;
import com.biblioteca.api.entity.Ejemplar;
import com.biblioteca.api.entity.EstadoEjemplar;
import com.biblioteca.api.entity.EstadoPrestamo;
import com.biblioteca.api.repository.PrestamoRepository;
import com.biblioteca.api.repository.UsuarioRepository;
import com.biblioteca.api.repository.EjemplarRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

import javax.management.RuntimeErrorException;

@Service
public class PrestamoService {
    
    private final PrestamoRepository prestamoRepository;
    private final UsuarioRepository usuarioRepository;
    private final EjemplarRepository ejemplarRepository;

    public PrestamoService(PrestamoRepository prestamoRepository,
                            UsuarioRepository usuarioRepository,
                            EjemplarRepository ejemplarRepository) {
        
            this.prestamoRepository = prestamoRepository;
            this.usuarioRepository = usuarioRepository;
            this.ejemplarRepository = ejemplarRepository;
    }

    public Prestamo registrar(Long usuarioId, Long ejemplarId) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + usuarioId) );

        Ejemplar ejemplar = ejemplarRepository.findById(ejemplarId)
            .orElseThrow(() -> new RuntimeException("Ejemplar no encontrado con id: " +ejemplarId));

        List<Prestamo> activosDelUsuario = 
            prestamoRepository.findByUsuarioIdAndEstadoPrestamo(usuarioId, EstadoPrestamo.ACTIVO);

        if(!activosDelUsuario.isEmpty()) {
            throw new RuntimeException("El usuario ya tiene un prestamo activo. No puede mas de uno");
        }
        if(ejemplar.getEstado() != EstadoEjemplar.DISPONIBLE) {
            throw new RuntimeException("El ejemplar no esta disponible");
        }

        Prestamo prestamo = new Prestamo();
        prestamo.setUsuario(usuario);
        prestamo.setEjemplar(ejemplar);
        prestamo.setLibro(ejemplar.getLibro());
        prestamo.setFechaPrestamo(LocalDate.now());
        prestamo.setFechaDevolucion(LocalDate.now().plusDays(15));
        prestamo.setEstadoPrestamo(EstadoPrestamo.ACTIVO);

        ejemplar.setEstado(EstadoEjemplar.PRESTADO);
        ejemplarRepository.save(ejemplar);

        return prestamoRepository.save(prestamo);
    }

    private Prestamo actualizarEstadoSegunFecha(Prestamo prestamo) {
        if(prestamo.getEstadoPrestamo() == EstadoPrestamo.DEVUELTO){
            return prestamo;
        }
        if(prestamo.getFechaDevolucion() != null && LocalDate.now().isAfter(prestamo.getFechaDevolucion()))  {
            prestamo.setEstadoPrestamo(EstadoPrestamo.VENCIDO);
        }else {
            prestamo.setEstadoPrestamo(EstadoPrestamo.ACTIVO);
        }
        return prestamo;
    
    }
    public List<Prestamo> listarPorUsuario(Long usuarioId) {
        List<Prestamo> prestamos = prestamoRepository.findByUsuarioId(usuarioId);
        prestamos.forEach(this::actualizarEstadoSegunFecha);
        return prestamos;
    }
    public List<Prestamo> listarPorLibro(Long libroId) {
        List<Prestamo> prestamos = prestamoRepository.findByLibroId(libroId);
        prestamos.forEach(this::actualizarEstadoSegunFecha);
        return prestamos;
    }
    public List<Prestamo> listarTodos() {
        List<Prestamo> prestamos = prestamoRepository.findAll();
        prestamos.forEach(this::actualizarEstadoSegunFecha);
        return prestamos;
    }
    
}
