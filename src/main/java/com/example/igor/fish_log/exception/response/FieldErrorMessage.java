package com.example.igor.fish_log.exception.response;

public record FieldErrorMessage(

        String field,
        String message
) {
}
