package com.example.flightbooking.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(FlightNotFoundException.class)
    public ResponseEntity<String> handleNotFound() {
        return ResponseEntity.status(404).body("Flight not found");
    }

    @ExceptionHandler(FlightFullException.class)
    public ResponseEntity<String> handleFull() {
        return ResponseEntity.status(409).body("Flight is full");
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleBadRequest(Exception e) {
        return ResponseEntity.status(400).body(e.getMessage());
    }
}