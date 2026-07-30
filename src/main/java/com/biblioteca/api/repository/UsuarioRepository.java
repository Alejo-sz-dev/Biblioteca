package com.biblioteca.api.repository;

import com.biblioteca.api.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UsuarioRepository extends JpaRepository<Usuario, Long> {


}
