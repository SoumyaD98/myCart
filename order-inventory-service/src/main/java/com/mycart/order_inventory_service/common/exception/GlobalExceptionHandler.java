package com.mycart.order_inventory_service.common.exception;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String,Object> handleNotFound(EntityNotFoundException ex){
        return Map.of(
                "timestamp", Instant.now().toString(),
                "status",404,
                "error","NOT_FOUND",
                "message",ex.getMessage()
        );
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String,Object> handleBadRequests(IllegalArgumentException ex){
        return Map.of(
                "timestamp", Instant.now().toString(),
                "status",400,
                "error","BAD_REQUEST",
                "message",ex.getMessage()
        );
    }
}
