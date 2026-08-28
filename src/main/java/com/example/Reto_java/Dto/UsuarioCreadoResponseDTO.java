package com.example.Reto_java.Dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class UsuarioCreadoResponseDTO {
    private Long id;
    private String mensaje;
}