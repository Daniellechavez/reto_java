package com.example.Reto_java.Repository;

import com.example.Reto_java.Entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{
    Optional<Usuario> findByNumeroIdentificacion(String numeroIdentificacion);

    boolean existsByCorreo(String correo);

    boolean existsByNumeroIdentificacion(String numeroIdentificacion);
}