package com.example.Reto_java.Mapper;

import com.example.Reto_java.Dto.NotificacionRequestDTO;
import com.example.Reto_java.Dto.NotificacionResponseDTO;
import com.example.Reto_java.Entity.Notificacion;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface NotificacionMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estado", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaEnvio", ignore = true)
    Notificacion toEntity(NotificacionRequestDTO dto);

    NotificacionResponseDTO toResponseDTO(Notificacion entity);
}