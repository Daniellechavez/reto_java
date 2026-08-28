package com.example.Reto_java.Repository;

import com.example.Reto_java.Entity.EstadoNotificacion;
import com.example.Reto_java.Entity.Notificacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificacionRepository extends JpaRepository<Notificacion, Long> {

    List<Notificacion> findByUsuarioId(Long usuarioId);

    long countByUsuarioIdAndEstado(Long usuarioId, EstadoNotificacion estado);
}