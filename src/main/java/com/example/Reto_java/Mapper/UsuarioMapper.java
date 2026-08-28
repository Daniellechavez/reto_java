package com.example.Reto_java.Mapper;


import com.example.Reto_java.Dto.UsuarioRequestDTO;
import com.example.Reto_java.Dto.UsuarioResponseDTO;
import com.example.Reto_java.Entity.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    Usuario toEntity(UsuarioRequestDTO Dto);

    UsuarioResponseDTO toResponseDTO(Usuario entity);


}
