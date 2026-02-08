package com.pessoais.processador_pdf_async.utils;

import org.springframework.stereotype.Service;

@Service
public class ValidatePDF {

    public boolean validateContent(String pdfText, String name, String cpf) {
        boolean validated = true;

        if (pdfText == null || pdfText.isEmpty()) {
            System.out.println("O conteúdo do PDF está vazio.");
            validated = false;
        } else {
            if (!pdfText.contains(name)) {
                System.out.println("O nome '" + name + "' não foi encontrado no conteúdo do PDF.");
                validated = false;
            }
            if (!pdfText.contains(cpf)) {
                System.out.println("O CPF '" + cpf + "' não foi encontrado no conteúdo do PDF.");
                validated = false;
            }
        }

        return validated;
    }
}
