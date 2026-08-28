package com.example.Reto_java.Dto;

import com.example.Reto_java.Entity.EstadoNotificacion;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class NotificacionCreadaResponseDTO {
    private Long id;
    private EstadoNotificacion estado;
}