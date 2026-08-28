package com.example.Reto_java.Controller;

import com.example.Reto_java.Dto.NotificacionCreadaResponseDTO;
import com.example.Reto_java.Dto.NotificacionRequestDTO;
import com.example.Reto_java.Dto.NotificacionResponseDTO;
import com.example.Reto_java.Entity.Notificacion;
import com.example.Reto_java.Service.NotificacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class NotificacionController {

    private final NotificacionService notificacionService;

    @PostMapping("/api/notificaciones")
    public ResponseEntity<NotificacionCreadaResponseDTO> crearNotificacion(
            @Valid @RequestBody NotificacionRequestDTO requestDTO) {

        Notificacion notificacion = notificacionService.crearNotificacion(requestDTO);

        NotificacionCreadaResponseDTO response = NotificacionCreadaResponseDTO.builder()
                .id(notificacion.getId())
                .estado(notificacion.getEstado())
                .build();

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/api/notificaciones/{id}")
    public ResponseEntity<NotificacionResponseDTO> consultarPorId(@PathVariable Long id) {
        NotificacionResponseDTO response = notificacionService.consultarPorId(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/api/usuarios/{id}/notificaciones")
    public ResponseEntity<java.util.List<NotificacionResponseDTO>> consultarPorUsuario(
            @PathVariable Long id) {

        java.util.List<NotificacionResponseDTO> response =
                notificacionService.consultarPorUsuario(id);
        return ResponseEntity.ok(response);
    }
}