package com.ejemplo.chatia.infrastructure.adapter.in.web;

import com.ejemplo.chatia.domain.exception.MensajeInvalidoException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MensajeInvalidoException.class)
    public ResponseEntity<Map<String, Object>> mensajeInvalido(MensajeInvalidoException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("status", 400, "error", ex.getMessage()));
    }
}
