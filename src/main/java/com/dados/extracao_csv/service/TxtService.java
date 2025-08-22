package com.dados.extracao_csv.service;

import com.dados.extracao_csv.domain.Usuario;
import com.dados.extracao_csv.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@Service
public class TxtService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public ResponseEntity<FileSystemResource> gerarArquivoTxt() throws IOException {
        // Buscando os usuários do banco
        List<Usuario> usuarios = usuarioRepository.findAll();

        // Criando arquivo temporário
        Path path = Files.createTempFile("usuarios", ".txt");

        // Escrevendo no arquivo temporário
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            for (Usuario usuario : usuarios) {
                String linha = usuario.getId() + ", " + usuario.getNome() + ", " + usuario.getEmail();
                writer.write(linha);
                writer.newLine();
            }
        }

        // Retornando o arquivo como download
        FileSystemResource resource = new FileSystemResource(path.toFile());
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=usuarios.txt")
                .contentType(MediaType.TEXT_PLAIN)
                .body(resource);
    }
}
