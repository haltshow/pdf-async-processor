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
        this.processadorPDFService.processarPDF(pdf, name, cpf);

        return ResponseEntity.ok("ok");
    }
}
