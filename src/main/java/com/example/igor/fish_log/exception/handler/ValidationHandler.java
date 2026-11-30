package com.example.igor.fish_log.exception.handler;

import com.example.igor.fish_log.exception.response.ErrorMessage;
import com.example.igor.fish_log.exception.response.FieldErrorMessage;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.Instant;
import java.util.List;

@RestControllerAdvice
public class ValidationHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorMessage> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpServletRequest request){

        List<FieldErrorMessage> details = ex.getBindingResult().getFieldErrors()
                .stream().map(f -> new FieldErrorMessage(f.getField(), f.getDefaultMessage()))
                .toList();

        ErrorMessage errorMessage = new ErrorMessage(
                Instant.now(),
                400,
                "BAD_REQUEST",
                "Invalid Request",
                request.getRequestURI(),
                details
        );

        return ResponseEntity.badRequest().body(errorMessage);
    }
}
