package com.agustin.fintech.service;

import com.agustin.fintech.dto.CrearUsuarioRequest;
import com.agustin.fintech.dto.UsuarioResponse;
import com.agustin.fintech.entity.Usuario;
import com.agustin.fintech.exception.UsuarioNoEncontradoException;
import com.agustin.fintech.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<UsuarioResponse> listar() {
        return usuarioRepository.findAll().stream().map(this::toResponse).toList();
    }

    public Usuario buscarEntidadPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNoEncontradoException(id));
    }

    public UsuarioResponse crear(CrearUsuarioRequest request) {
        Usuario usuario = new Usuario(request.nombre(), request.apellido(), request.email());
        return toResponse(usuarioRepository.save(usuario));
    }

    private UsuarioResponse toResponse(Usuario usuario) {
        return new UsuarioResponse(usuario.getId(), usuario.getNombre(), usuario.getApellido(), usuario.getEmail());
    }
}
