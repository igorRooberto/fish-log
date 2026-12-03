package com.example.igor.fish_log.exception.handler;

import com.example.igor.fish_log.exception.response.ErrorMessage;
import com.example.igor.fish_log.exception.response.FieldErrorMessage;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingPathVariableException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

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

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<ErrorMessage> handleMethodValidation(HandlerMethodValidationException ex, HttpServletRequest request) {

        List<FieldErrorMessage> fieldErrors = ex.getParameterValidationResults().stream()
                .flatMap(result -> {
                    String paramName = result.getMethodParameter().getParameterName();
                    String fieldName = (paramName != null) ? paramName : "parameter";

                    return result.getResolvableErrors().stream()
                            .map(error -> new FieldErrorMessage(fieldName, error.getDefaultMessage()));
                })
                .toList();

        ErrorMessage error = new ErrorMessage(
                Instant.now(),
                HttpStatus.BAD_REQUEST.value(),
                "BAD_REQUEST",
                "Validation error",
                request.getRequestURI(),
                fieldErrors
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);

    }

    @ExceptionHandler(MissingPathVariableException.class)
    public ResponseEntity<ErrorMessage> handleMissingPathVariable(MissingPathVariableException ex, HttpServletRequest request) {
        List<FieldErrorMessage> fieldErrors = List.of(
                new FieldErrorMessage(ex.getVariableName(), "Required path variable is missing")
        );

        ErrorMessage error = new ErrorMessage(
                Instant.now(),
                HttpStatus.BAD_REQUEST.value(),
                "BAD_REQUEST",
                "Missing path variable",
                request.getRequestURI(),
                fieldErrors
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorMessage> handleTypeMismatch(MethodArgumentTypeMismatchException ex, HttpServletRequest request){

        String expectedType = ex.getRequiredType() != null
                ? ex.getRequiredType().getSimpleName()
                : "valid type";

        String message = String.format("Invalid value '%s'. Expected type: %s", ex.getValue(), expectedType);

        List<FieldErrorMessage> fieldErrors = List.of(
                new FieldErrorMessage(ex.getName(), message)
        );

        ErrorMessage error = new ErrorMessage(
                Instant.now(),
                HttpStatus.BAD_REQUEST.value(),
                "BAD_REQUEST",
                "Invalid parameter type",
                request.getRequestURI(),
                fieldErrors
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

}




