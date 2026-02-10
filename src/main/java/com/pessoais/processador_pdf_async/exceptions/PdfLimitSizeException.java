package com.pessoais.processador_pdf_async.exceptions;

public class PdfLimitSizeException extends RuntimeException {
    public PdfLimitSizeException() {super ("O PDF enviado excede o limite de tamanho permitido. Por favor, envie um arquivo PDF menor.");}

    public PdfLimitSizeException(String message) {super(message);}
}
