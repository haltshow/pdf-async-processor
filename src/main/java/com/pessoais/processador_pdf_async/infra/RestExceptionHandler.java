package com.pessoais.processador_pdf_async.infra;

import com.pessoais.processador_pdf_async.exceptions.IsNotPdfException;
import com.pessoais.processador_pdf_async.exceptions.PdfIsEmptyException;
import com.pessoais.processador_pdf_async.exceptions.PdfLimitSizeException;
import com.pessoais.processador_pdf_async.exceptions.PdfReadException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class RestExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(PdfIsEmptyException.class)
    private ResponseEntity<RestErrorMessage> pdfIsEmptyHandler(PdfIsEmptyException ex) {
        RestErrorMessage responseError = new RestErrorMessage(HttpStatus.BAD_REQUEST, ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseError);
    }

    @ExceptionHandler(IsNotPdfException.class)
    private ResponseEntity<RestErrorMessage> isNotPdfHandler(IsNotPdfException ex) {
        RestErrorMessage responseError = new RestErrorMessage(HttpStatus.BAD_REQUEST, ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseError);
    }

    @ExceptionHandler(PdfLimitSizeException.class)
    private ResponseEntity<RestErrorMessage> pdfLimitSizeHandler(PdfLimitSizeException ex) {
        RestErrorMessage responseError = new RestErrorMessage(HttpStatus.BAD_REQUEST, ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseError);
    }

    @ExceptionHandler(PdfReadException.class)
    private ResponseEntity<RestErrorMessage> pdfReadHandler(PdfReadException ex) {
        RestErrorMessage responseError = new RestErrorMessage(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(responseError);
    }
}
