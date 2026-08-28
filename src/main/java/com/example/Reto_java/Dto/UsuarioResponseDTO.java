package com.example.Reto_java.Dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioResponseDTO implements Serializable {

    private Long id;
    private String nombres;
    private String apellidos;
    private String numeroIdentificacion;
    private String correo;
    private String telefono;
    private String direccion;
    private LocalDateTime fechaCreacion;
}
