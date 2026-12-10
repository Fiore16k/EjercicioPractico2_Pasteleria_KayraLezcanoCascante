package com.dulceantojo.pasteleria.repository;

import com.dulceantojo.pasteleria.domain.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    Optional<Usuario> findByUsername(String username);
    Optional<Usuario> findByCorreo(String correo);
    Optional<Usuario> findByTokenActivacion(String tokenActivacion);  
    Optional<Usuario> findByUsernameAndActivoTrue(String username);
}
