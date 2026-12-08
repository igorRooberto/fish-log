package com.example.igor.fish_log.shared.exception.response;

import java.time.Instant;
import java.util.List;

public record ErrorMessage(

        Instant timeStamp,
        int status,
        String error,
        String message,
        String pathURI,
        List<FieldErrorMessage> details
) {
}
