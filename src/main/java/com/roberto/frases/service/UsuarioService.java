package com.roberto.frases.service;

import com.roberto.frases.dto.UsuarioDTO;
import com.roberto.frases.dto.UsuarioRegisterDTO;
import com.roberto.frases.model.Usuario;
import com.roberto.frases.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UsuarioDTO register(UsuarioRegisterDTO registerDTO) {
        if (usuarioRepository.findByUsername(registerDTO.getUsername()).isPresent()) {
            throw new RuntimeException("El nombre de usuario ya existe");
        }

        Usuario usuario = new Usuario();
        usuario.setUsername(registerDTO.getUsername());
        usuario.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
        usuario.setRole(registerDTO.getRole() != null ? registerDTO.getRole() : "STANDARD");

        Usuario savedUsuario = usuarioRepository.save(usuario);
        return mapToDTO(savedUsuario);
    }

    private UsuarioDTO mapToDTO(Usuario usuario) {
        return new UsuarioDTO(usuario.getId(), usuario.getUsername(), usuario.getRole());
    }
}
