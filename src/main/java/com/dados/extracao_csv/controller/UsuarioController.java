package com.dados.extracao_csv.controller;

import com.dados.extracao_csv.domain.Usuario;
import com.dados.extracao_csv.domain.dto.UsuarioDTO;
import com.dados.extracao_csv.service.ExcelService;
import com.dados.extracao_csv.service.TxtService;
import com.dados.extracao_csv.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private ExcelService excelService;

    @Autowired
    private TxtService txtService;

    @Autowired
    private UsuarioService usuarioService;


    @PostMapping("/importar")
    public ResponseEntity<String> importarExcel(@RequestParam("arquivo") MultipartFile arquivo) {
        try {
            List<UsuarioDTO> usuarios = excelService.lerUsuariosDoExcel(arquivo);
            for (UsuarioDTO usuario : usuarios) {
                Usuario usuarioModel = new Usuario();
                usuarioModel.setId(usuario.id());
                usuarioModel.setNome(usuario.nome());
                usuarioModel.setEmail(usuario.email());
                usuarioService.salvarUsuario(usuarioModel);
            }
            return ResponseEntity.ok("Importação de Excel concluída com sucesso!");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro ao importar Excel: " + e.getMessage());
        }
    }

    @GetMapping("/exportar-txt")
    public ResponseEntity<FileSystemResource> gerarTxt() {
        try {
            return txtService.gerarArquivoTxt();
        } catch (IOException e) {
            throw new RuntimeException("Erro ao gerar o arquivo TXT", e);
        }
    }
}

