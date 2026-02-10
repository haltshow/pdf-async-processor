package com.pessoais.processador_pdf_async.services;

import com.pessoais.processador_pdf_async.domains.PdfMessage;
import com.pessoais.processador_pdf_async.exceptions.IsNotPdfException;
import com.pessoais.processador_pdf_async.exceptions.PdfIsEmptyException;
import com.pessoais.processador_pdf_async.exceptions.PdfLimitSizeException;
import com.pessoais.processador_pdf_async.exceptions.PdfReadException;
import com.pessoais.processador_pdf_async.producers.SqsProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.UUID;

@Service
public class ProcessadorPDFService {
    @Autowired
    SqsProducer producer;
    public void processarPDF(MultipartFile pdf, String nameToSearch, String cpfToSearch) {
        try {
            validatePdf(pdf);
            byte[] pdfBytes = pdf.getBytes();
            String pdfBase64 = Base64.getEncoder().encodeToString(pdfBytes);
            String requestId = UUID.randomUUID().toString();
            PdfMessage pdfMessage = new PdfMessage(pdf.getOriginalFilename(), pdf.getSize(), pdfBase64, pdf.getContentType(), LocalDateTime.now(), requestId, nameToSearch, cpfToSearch);

            producer.sendPdfMessage(pdfMessage);
        } catch (IOException e) {
            throw new PdfReadException();
        }
    }

    private void validatePdf(MultipartFile pdf) {
        if (pdf.isEmpty()) {
            throw new PdfIsEmptyException();
        }
        if (!pdf.getContentType().equals("application/pdf")) {
            throw new IsNotPdfException();
        }
        long limiteBytes = 256 * 1024; // 256KB
        if (pdf.getSize() > limiteBytes) {
            throw new PdfLimitSizeException();
        }
    }
}
