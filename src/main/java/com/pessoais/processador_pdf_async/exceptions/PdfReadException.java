package com.pessoais.processador_pdf_async.exceptions;

public class PdfReadException extends RuntimeException {
    public PdfReadException() { super ("Erro ao ler o arquivo PDF. Verifique se o arquivo está corrompido ou se é um PDF válido."); }

    public PdfReadException (String message) { super(message); }
}
