package com.example.Reto_java.Service;

import com.example.Reto_java.Dto.UsuarioRequestDTO;
import com.example.Reto_java.Dto.UsuarioResponseDTO;
import com.example.Reto_java.Entity.Usuario;
import com.example.Reto_java.Exception.DuplicateResourceException;
import com.example.Reto_java.Exception.ResourceNotFoundException;
import com.example.Reto_java.Mapper.UsuarioMapper;
import com.example.Reto_java.Repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    @Transactional
    public Usuario crearUsuario(UsuarioRequestDTO requestDTO) {

        if (usuarioRepository.existsByCorreo(requestDTO.getCorreo())) {
            throw new DuplicateResourceException(
                    "Ya existe un usuario registrado con el correo: " + requestDTO.getCorreo());
        }

        if (usuarioRepository.existsByNumeroIdentificacion(requestDTO.getNumeroIdentificacion())) {
            throw new DuplicateResourceException(
                    "Ya existe un usuario registrado con el número de identificación: "
                            + requestDTO.getNumeroIdentificacion());
        }

        Usuario usuario = usuarioMapper.toEntity(requestDTO);
        return usuarioRepository.save(usuario);
    }

    @Cacheable(value = "usuarios", key = "#id")
    @Transactional(readOnly = true)
    public UsuarioResponseDTO consultarPorId(Long id) {
        System.out.println(">>> Consultando en POSTGRES (no estaba en caché) - id: " + id);
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario no encontrado con id: " + id));
        return usuarioMapper.toResponseDTO(usuario);
    }

    @Cacheable(value = "usuarios", key = "#numeroIdentificacion")
    @Transactional(readOnly = true)
    public UsuarioResponseDTO consultarPorIdentificacion(String numeroIdentificacion) {
        System.out.println(">>> Consultando en POSTGRES (no estaba en caché) - identificacion: " + numeroIdentificacion);
        Usuario usuario = usuarioRepository.findByNumeroIdentificacion(numeroIdentificacion)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario no encontrado con número de identificación: " + numeroIdentificacion));
        return usuarioMapper.toResponseDTO(usuario);
    }

    @CacheEvict(value = "usuarios", key = "#id")
    @Transactional
    public UsuarioResponseDTO actualizarUsuario(Long id, UsuarioRequestDTO requestDTO) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario no encontrado con id: " + id));

        usuario.setNombres(requestDTO.getNombres());
        usuario.setApellidos(requestDTO.getApellidos());
        usuario.setTelefono(requestDTO.getTelefono());
        usuario.setDireccion(requestDTO.getDireccion());

        Usuario actualizado = usuarioRepository.save(usuario);
        return usuarioMapper.toResponseDTO(actualizado);
    }
}