package com.dados.extracao_csv.service;

import com.dados.extracao_csv.domain.Usuario;

import java.util.ArrayList;
import java.util.List;

import com.dados.extracao_csv.domain.dto.UsuarioDTO;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ExcelService {

    public List<UsuarioDTO> lerUsuariosDoExcel(MultipartFile arquivo) {
        List<UsuarioDTO> usuarios = new ArrayList<>();
        try (Workbook workbook = WorkbookFactory.create(arquivo.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);
            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // pular cabeçalho
                Long id = (long) row.getCell(0).getNumericCellValue();
                String nome = row.getCell(1).getStringCellValue();
                System.out.println("Nome: " + row.getCell(1).getStringCellValue());
                String email = row.getCell(2).getStringCellValue();
                System.out.println("Email: " + row.getCell(2).getStringCellValue());

                usuarios.add(new UsuarioDTO(id, nome, email));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return usuarios;
    }

}
