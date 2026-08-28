package com.example.Reto_java.Service;

import com.example.Reto_java.Dto.NotificacionRequestDTO;
import com.example.Reto_java.Dto.NotificacionResponseDTO;
import com.example.Reto_java.Entity.EstadoNotificacion;
import com.example.Reto_java.Entity.Notificacion;
import com.example.Reto_java.Exception.MaxPendingNotificationsException;
import com.example.Reto_java.Exception.ResourceNotFoundException;
import com.example.Reto_java.Mapper.NotificacionMapper;
import com.example.Reto_java.Messaging.NotificacionProducer;
import com.example.Reto_java.Repository.NotificacionRepository;
import com.example.Reto_java.Repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificacionService {

    private static final int MAX_NOTIFICACIONES_PENDIENTES = 10;

    private final NotificacionRepository notificacionRepository;
    private final UsuarioRepository usuarioRepository;
    private final NotificacionMapper notificacionMapper;
    private final NotificacionProducer notificacionProducer;

    @Transactional
    public Notificacion crearNotificacion(NotificacionRequestDTO requestDTO) {

        // 1. Validar que el usuario existe
        if (!usuarioRepository.existsById(requestDTO.getUsuarioId())) {
            throw new ResourceNotFoundException(
                    "Usuario no encontrado con id: " + requestDTO.getUsuarioId());
        }

        // 2. Validar el límite de notificaciones pendientes
        long pendientes = notificacionRepository.countByUsuarioIdAndEstado(
                requestDTO.getUsuarioId(), EstadoNotificacion.PENDIENTE);

        if (pendientes >= MAX_NOTIFICACIONES_PENDIENTES) {
            throw new MaxPendingNotificationsException(
                    "El usuario ya posee el máximo de notificaciones pendientes permitidas");
        }

        // 3. Guardar la notificación (estado PENDIENTE se asigna en @PrePersist)
        Notificacion notificacion = notificacionMapper.toEntity(requestDTO);
        Notificacion guardada = notificacionRepository.save(notificacion);


        //     Ahora publicamos el mensaje, enviando el id de la notificación
        //     recién guardada al Exchange de RabbitMQ, para que el Consumer
        //     lo procese de forma asíncrona.
        notificacionProducer.publicarNotificacionCreada(guardada.getId());

        return guardada;
    }

    @Transactional(readOnly = true)
    public NotificacionResponseDTO consultarPorId(Long id) {
        Notificacion notificacion = notificacionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Notificación no encontrada con id: " + id));
        return notificacionMapper.toResponseDTO(notificacion);
    }

    @Transactional(readOnly = true)
    public List<NotificacionResponseDTO> consultarPorUsuario(Long usuarioId) {

        if (!usuarioRepository.existsById(usuarioId)) {
            throw new ResourceNotFoundException(
                    "Usuario no encontrado con id: " + usuarioId);
        }

        return notificacionRepository.findByUsuarioId(usuarioId).stream()
                .map(notificacionMapper::toResponseDTO)
                .toList();
    }

    //  usado por el Consumer para actualizar el estado, después de "procesar" la notificación.

    @Transactional
    public void actualizarEstadoProcesamiento(Long notificacionId, EstadoNotificacion nuevoEstado) {
        Notificacion notificacion = notificacionRepository.findById(notificacionId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Notificación no encontrada con id: " + notificacionId));

        notificacion.setEstado(nuevoEstado);
        notificacion.setFechaEnvio(java.time.LocalDateTime.now());
        notificacionRepository.save(notificacion);
    }
}