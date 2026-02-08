package com.pessoais.processador_pdf_async.services;

import com.pessoais.processador_pdf_async.domains.PdfMessage;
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
    public void processarPDF(MultipartFile pdf, String nameToSearch, String cpfToSearch) throws IOException {
        byte[] pdfBytes = pdf.getBytes();
        String pdfBase64 = Base64.getEncoder().encodeToString(pdfBytes);
        String requestId = UUID.randomUUID().toString();
        PdfMessage pdfMessage = new PdfMessage(pdf.getOriginalFilename(), pdf.getSize(), pdfBase64, pdf.getContentType(), LocalDateTime.now(), requestId, nameToSearch, cpfToSearch);

        producer.sendPdfMessage(pdfMessage);
    }
}
