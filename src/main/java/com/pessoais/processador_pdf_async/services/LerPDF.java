package com.pessoais.processador_pdf_async.services;

import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.UUID;

@Service
public class LerPDF {

    private Tesseract tesseract;

    public LerPDF() {
        try {
            tesseract = new Tesseract();
            
            File tessdataFolder = ResourceUtils.getFile("classpath:tessdata");
            tesseract.setDatapath(tessdataFolder.getAbsolutePath());
            
            tesseract.setLanguage("por");
            
            System.out.println("Tesseract inicializado com sucesso!");
        } catch (FileNotFoundException e) {
            System.err.println("Erro ao inicializar Tesseract: " + e.getMessage());
            System.err.println("Certifique-se de que a pasta tessdata existe em src/main/resources/");
        }
    }

    public String processarPdfBase64(String pdfBase64, String nomeArquivo) throws IOException, TesseractException {
        System.out.println("Iniciando processamento OCR do arquivo: " + nomeArquivo);
        
        // Decodifica o Base64 para bytes
        byte[] pdfBytes = Base64.getDecoder().decode(pdfBase64);
        
        // Cria um arquivo temporário
        Path tempFile = Files.createTempFile("pdf-temp-" + UUID.randomUUID(), ".pdf");
        
        try {
            // Escreve os bytes no arquivo temporário
            try (FileOutputStream fos = new FileOutputStream(tempFile.toFile())) {
                fos.write(pdfBytes);
            }
            
            System.out.println("Arquivo temporário criado: " + tempFile.toString());
            System.out.println("Tamanho: " + pdfBytes.length + " bytes");
            
            // Processa o OCR
            String textoExtraido = tesseract.doOCR(tempFile.toFile());

            System.out.println("OCR concluído com sucesso!");
            System.out.println("Texto extraído (" + textoExtraido.length() + " caracteres)");
            
            return textoExtraido;
            
        } finally {
            // Garante que o arquivo temporário será deletado
            try {
                Files.deleteIfExists(tempFile);
                System.out.println("Arquivo temporário removido: " + tempFile.toString());
            } catch (IOException e) {
                System.err.println("Aviso: Não foi possível remover arquivo temporário: " + e.getMessage());
            }
        }
    }
}
