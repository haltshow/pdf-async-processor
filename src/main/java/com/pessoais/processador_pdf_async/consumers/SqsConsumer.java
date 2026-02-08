package com.pessoais.processador_pdf_async.consumers;

import com.pessoais.processador_pdf_async.domains.PdfMessage;
import com.pessoais.processador_pdf_async.services.LerPDF;
import com.pessoais.processador_pdf_async.utils.ValidatePDF;
import io.awspring.cloud.sqs.annotation.SqsListener;
import net.sourceforge.tess4j.TesseractException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class SqsConsumer {

    @Autowired
    private LerPDF lerPdfService;

    @Autowired
    private ValidatePDF validatePDF;

    @SqsListener("fila-pdfs-a-processar")
    public void listen(PdfMessage pdfMessage) {
        System.out.println("========================================");
        System.out.println("PDF recebido da fila SQS!");
        System.out.println("Nome: " + pdfMessage.nomeArquivo());
        System.out.println("Tamanho: " + pdfMessage.tamanho() + " bytes");
        System.out.println("Request ID: " + pdfMessage.requestId());
        System.out.println("Data Upload: " + pdfMessage.dataUpload());
        System.out.println("========================================");

        try {
            // Processa o PDF e extrai o texto via OCR
            String textoExtraido = lerPdfService.processarPdfBase64(
                pdfMessage.conteudoBase64(), 
                pdfMessage.nomeArquivo()
            );

            boolean validated = validatePDF.validateContent(textoExtraido, pdfMessage.nameToSearch(), pdfMessage.cpfToSearch());
            System.out.println("Validação do conteúdo: " + (validated ? "Sucesso" : "Falha"));
        } catch (IOException e) {
            System.err.println("Erro ao processar arquivo: " + e.getMessage());
            e.printStackTrace();
            // TODO: Adicionar lógica de retry ou dead letter queue
            
        } catch (TesseractException e) {
            System.err.println("Erro no OCR: " + e.getMessage());
            e.printStackTrace();
            // TODO: Adicionar lógica de tratamento de erro de OCR
        }
    }
}
