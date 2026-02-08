package com.pessoais.processador_pdf_async.domains;

import java.time.LocalDateTime;

public record PdfMessage(String nomeArquivo, Long tamanho, String conteudoBase64, String contentType, LocalDateTime dataUpload, String requestId, String nameToSearch, String cpfToSearch) {
}
