package com.example.Reto_java.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NotificacionRequestDTO {

    @NotNull(message = "El campo usuarioId es obligatorio")
    private Long usuarioId;

    @NotBlank(message = "El campo mensaje es obligatorio")
    @Size(max = 500, message = "mensaje no puede superar los 500 caracteres")
    private String mensaje;
}