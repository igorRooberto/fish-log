package com.example.igor.fish_log.exception.handler;

import com.example.igor.fish_log.exception.custom.ConflictException;
import com.example.igor.fish_log.exception.response.ErrorMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;

import static org.junit.jupiter.api.Assertions.*;

public class ApplicationHandlerTest {

    private ApplicationHandler applicationHandler;

    @BeforeEach
    void setUp(){
        applicationHandler = new ApplicationHandler();
    }

    @Test
    void shouldReturnConflictWhenConflictExceptionIsThrown() {
        ConflictException exception = new
                ConflictException("A fish species already exists");

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI("/api/v1/fish-species");

        ResponseEntity<ErrorMessage> response =
                applicationHandler.handleConflictException(exception, request);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());

        ErrorMessage errorMessage = response.getBody();

        assertNotNull(errorMessage);
        assertNotNull(errorMessage.timeStamp());
        assertEquals(409, errorMessage.status());
        assertEquals("CONFLICT", errorMessage.error());
        assertEquals("A fish species already exists", errorMessage.message());
        assertEquals("/api/v1/fish-species", errorMessage.pathURI());
        assertTrue(errorMessage.details().isEmpty());
    }
}
