package com.example.Reto_java.Controller;

import com.example.Reto_java.Dto.UsuarioCreadoResponseDTO;
import com.example.Reto_java.Dto.UsuarioRequestDTO;
import com.example.Reto_java.Dto.UsuarioResponseDTO;
import com.example.Reto_java.Entity.Usuario;
import com.example.Reto_java.Service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<UsuarioCreadoResponseDTO> crearUsuario(
            @Valid @RequestBody UsuarioRequestDTO requestDTO) {

        Usuario usuarioCreado = usuarioService.crearUsuario(requestDTO);

        UsuarioCreadoResponseDTO response = UsuarioCreadoResponseDTO.builder()
                .id(usuarioCreado.getId())
                .mensaje("Usuario creado correctamente")
                .build();

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> consultarPorId(@PathVariable Long id) {
        UsuarioResponseDTO response = usuarioService.consultarPorId(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/identificacion/{numeroIdentificacion}")
    public ResponseEntity<UsuarioResponseDTO> consultarPorIdentificacion(
            @PathVariable String numeroIdentificacion) {

        UsuarioResponseDTO response = usuarioService.consultarPorIdentificacion(numeroIdentificacion);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> actualizarUsuario(
            @PathVariable Long id,
            @Valid @RequestBody UsuarioRequestDTO requestDTO) {

        UsuarioResponseDTO response = usuarioService.actualizarUsuario(id, requestDTO);
        return ResponseEntity.ok(response);
    }
}