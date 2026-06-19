package com.andesfin.service;

import com.andesfin.dto.UsuarioDTO;
import com.andesfin.entity.Usuario;
import com.andesfin.exception.ResourceNotFoundException;
import com.andesfin.mapper.EntityMapper;
import com.andesfin.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final EntityMapper entityMapper;

    public List<UsuarioDTO> listarTodos() {
        return usuarioRepository.findAll().stream()
                .map(entityMapper::toUsuarioDTO)
                .toList();
    }

    public UsuarioDTO obtenerPorId(UUID id) {
        return entityMapper.toUsuarioDTO(buscarEntidad(id));
    }

    @Transactional
    public UsuarioDTO crear(UsuarioDTO dto) {
        Usuario usuario = entityMapper.toUsuarioEntity(dto);
        usuario.setId(null);
        return entityMapper.toUsuarioDTO(usuarioRepository.save(usuario));
    }

    @Transactional
    public UsuarioDTO actualizar(UUID id, UsuarioDTO dto) {
        Usuario existente = buscarEntidad(id);
        existente.setNombre(dto.getNombre());
        existente.setEmail(dto.getEmail());
        existente.setCapitalDisponible(dto.getCapitalDisponible());
        return entityMapper.toUsuarioDTO(usuarioRepository.save(existente));
    }

    @Transactional
    public void eliminar(UUID id) {
        if (!usuarioRepository.existsById(id)) {
            throw new ResourceNotFoundException("Usuario no encontrado con id: " + id);
        }
        usuarioRepository.deleteById(id);
    }

    public Usuario buscarEntidad(UUID id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id: " + id));
    }
}
