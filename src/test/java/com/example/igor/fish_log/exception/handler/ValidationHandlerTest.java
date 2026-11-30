package com.example.igor.fish_log.exception.handler;
import com.example.igor.fish_log.exception.response.ErrorMessage;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class ValidationHandlerTest {

    private ValidationHandler handler;

    private MethodArgumentNotValidException exception;
    private BindingResult bindingResult;
    private HttpServletRequest request;

    @BeforeEach
    void setUp() {
        handler = new ValidationHandler();

        exception = mock(MethodArgumentNotValidException.class);
        bindingResult = mock(BindingResult.class);
        request = mock(HttpServletRequest.class);
    }

    @Test
    void shouldReturnBadRequestWhenRequestValidationFails() {

        FieldError commonNameError = new FieldError(
                "fishSpecieRequestDTO",
                "commonName",
                "Common name is required"
        );

        FieldError descriptionError = new FieldError(
                "fishSpecieRequestDTO",
                "description",
                "Species description is required"
        );

        when(exception.getBindingResult()).thenReturn(bindingResult);
        when(bindingResult.getFieldErrors()).thenReturn(List.of(commonNameError, descriptionError));
        when(request.getRequestURI()).thenReturn("/api/v1/fish-species");

        ResponseEntity<ErrorMessage> response = handler.handleMethodArgumentNotValid(exception, request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());

        ErrorMessage errorMessage = response.getBody();

        assertNotNull(errorMessage);
        assertNotNull(errorMessage.timeStamp());
        assertEquals(400, errorMessage.status());
        assertEquals("BAD_REQUEST", errorMessage.error());
        assertEquals("Invalid Request", errorMessage.message());
        assertEquals("/api/v1/fish-species", errorMessage.pathURI());

        assertEquals(2, errorMessage.details().size());

        assertEquals("commonName", errorMessage.details().getFirst().field());
        assertEquals("Common name is required", errorMessage.details().getFirst().message());

        assertEquals("description", errorMessage.details().get(1).field());
        assertEquals("Species description is required", errorMessage.details().get(1).message());
    }

}
