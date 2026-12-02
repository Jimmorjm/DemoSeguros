package com.example.seguros.demo.error;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {


	@ExceptionHandler(NotFoundExceptionCustom.class)
    public ResponseEntity<ErrorResponseCustom> handleNotFound(NotFoundExceptionCustom ex) {
        ErrorResponseCustom body = new ErrorResponseCustom(
            HttpStatus.NOT_FOUND.value(),
            HttpStatus.NOT_FOUND.getReasonPhrase(),
            ex.getMessage(),
            Instant.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

	@ExceptionHandler(BadRequestExceptionCustom.class)
    public ResponseEntity<ErrorResponseCustom> handleNotFound(BadRequestExceptionCustom ex) {
        ErrorResponseCustom body = new ErrorResponseCustom(
            HttpStatus.BAD_REQUEST.value(),
            HttpStatus.BAD_REQUEST.getReasonPhrase(),
            ex.getMessage(),
            Instant.now()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseCustom> handleGeneric(Exception ex) {
    	ErrorResponseCustom body = new ErrorResponseCustom(
            HttpStatus.INTERNAL_SERVER_ERROR.value(),
            HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
            "Error interno del servidor",
            Instant.now()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }

    @ExceptionHandler(InternalServerErrorExceptionCustom.class)
    public ResponseEntity<ErrorResponseCustom> handleCustomGeneric(Exception ex) {
    	ErrorResponseCustom body = new ErrorResponseCustom(
            HttpStatus.INTERNAL_SERVER_ERROR.value(),
            HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
            "Error interno dssssssel servidor",
            Instant.now()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }

}
