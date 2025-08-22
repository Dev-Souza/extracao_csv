package com.dados.extracao_csv.service;

import com.dados.extracao_csv.domain.Usuario;
import com.dados.extracao_csv.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    public void salvarUsuario(Usuario usuario) {
        repository.save(usuario);
    }
}

