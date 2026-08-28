package com.example.Reto_java.Dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioRequestDTO {

    @NotBlank(message = "el campo nombre es obligatorio")
    @Size( min = 3, max = 100, message = "nombres debe tener entre 3 y 100 caracteres")
    private String nombres;


    @NotBlank(message = "El campo apellidos es obligatorio")
    @Size(min = 3, max = 100, message = "apellidos debe tener entre 3 y 100 caracteres")
    private String apellidos;

    @NotBlank(message = "El campo numeroIdentificacion es obligatorio")
    @Pattern(regexp = "\\d+", message = "numeroIdentificacion solo debe contener números")
    @Size(min = 5, max = 20, message = "numeroIdentificacion debe tener entre 5 y 20 caracteres")
    private String numeroIdentificacion;

    @NotBlank(message = "El campo correo es obligatorio")
    @Email(message = "correo debe tener un formato válido")
    private String correo;

    @Pattern(regexp = "\\d*", message = "telefono solo debe contener números")
    private String telefono;

    @NotBlank(message = "El campo direccion es obligatorio")
    @Size(min = 10, message = "direccion debe tener mínimo 10 caracteres")
    private String direccion;
}
