package com.pessoais.processador_pdf_async.controllers;

import com.pessoais.processador_pdf_async.services.LerPDF;
import com.pessoais.processador_pdf_async.services.ProcessadorPDFService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/processar-pdf")
public class ProcessadorPDF {
    @Autowired
    ProcessadorPDFService processadorPDFService;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadPdf(@RequestParam("file") MultipartFile pdf, @RequestParam(value = "name") String name, @RequestParam(value = "cpf") String cpf) {
        try {
            if (pdf.isEmpty()) {
                return ResponseEntity.badRequest().body("Nenhum arquivo selecionado.");
            }
            if (!pdf.getContentType().equals("application/pdf")) {
                return ResponseEntity.badRequest().body("Apenas arquivos PDF são aceitos.");
            }
            long limiteBytes = 256 * 1024; // 256KB
            if (pdf.getSize() > limiteBytes) {
                return ResponseEntity.badRequest()
                    .body("Arquivo muito grande. Tamanho máximo: 256KB. Tamanho enviado: " + 
                          (pdf.getSize() / 1024) + "KB");
            }

            this.processadorPDFService.processarPDF(pdf, name, cpf);

            return ResponseEntity.ok("ok");
                
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Erro ao processar arquivo: " + e.getMessage());
        }
    }
}
