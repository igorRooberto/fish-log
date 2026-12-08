package com.example.igor.fish_log.shared.exception.response;

public record FieldErrorMessage(

        String field,
        String message
) {
}
