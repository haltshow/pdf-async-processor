package com.pessoais.processador_pdf_async.producers;

import com.pessoais.processador_pdf_async.domains.PdfMessage;
import io.awspring.cloud.sqs.operations.SqsTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SqsProducer {
        @Autowired
        SqsTemplate producer;

        public void sendMessage(String message) {
            var SQS = "fila-pdfs-a-processar";
            producer.send(SQS, message);
        }

        public void sendPdfMessage(PdfMessage pdfMessage) {
            try {
                var SQS = "fila-pdfs-a-processar";
                producer.send(SQS, pdfMessage);
            } catch (Exception e) {
                throw new RuntimeException("Erro ao serializar mensagem PDF para JSON", e);
            }
        }
}
