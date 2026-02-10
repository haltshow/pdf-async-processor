package com.pessoais.processador_pdf_async.exceptions;

public class IsNotPdfException extends RuntimeException {
    public IsNotPdfException() {
        super("O arquivo enviado não é um PDF. Por favor, envie um arquivo PDF válido.");
    }
    public IsNotPdfException(String message) {super(message);}
}
