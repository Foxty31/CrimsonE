package com.crimsone.camps.service;

import com.crimsone.camps.model.Role;
import com.crimsone.camps.model.Usuario;
import com.crimsone.camps.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder encoder;

    public UsuarioService(UsuarioRepository repository, PasswordEncoder encoder){
        this.repository = repository;
        this.encoder = encoder;
    }

    public Usuario cadastrar(String nome, String email, String senhaPura) {
        if (repository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email já cadastrado");
        }
        Usuario u = new Usuario();
        u.setNome(nome);
        u.setEmail(email);
        u.setSenha(encoder.encode(senhaPura));
        u.setRole(Role.JOGADOR);
        return repository.save(u);
    }
}
