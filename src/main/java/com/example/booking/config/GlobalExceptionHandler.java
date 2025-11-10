package com.example.booking.config;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>> handleAll(Exception ex) {
        ex.printStackTrace(); // dev: prints to console
        Map<String,Object> body = Map.of(
            "error", "internal-server-error",
            "exception", ex.getClass().getSimpleName(),
            "message", ex.getMessage()
        );
        return ResponseEntity.status(500).body(body);
    }
}
