package com.dados.extracao_csv.domain.dto;

public record UsuarioDTO(
        Long id,
        String nome,
        String email
) {
}
