package com.pessoais.processador_pdf_async.exceptions;

public class PdfIsEmptyException extends RuntimeException {
    public PdfIsEmptyException() {
        super("O PDF enviado está vazio. Por favor, envie um arquivo PDF válido.");
    }
    public PdfIsEmptyException(String message) {super(message);}
}
