package com.dados.extracao_csv.repository;

import com.dados.extracao_csv.domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}

