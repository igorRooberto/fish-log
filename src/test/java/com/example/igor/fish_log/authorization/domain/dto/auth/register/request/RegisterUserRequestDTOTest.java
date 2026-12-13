package com.example.igor.fish_log.authorization.domain.dto.auth.register.request;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class RegisterUserRequestDTOTest {

    private static Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    @DisplayName("Should pass validation when all fields are valid")
    void shouldPassValidationWhenAllFieldsAreValid() {
        //arrange
        RegisterUserRequestDTO dto = new RegisterUserRequestDTO(
                "user@example.com",
                "Strong@123"
        );

        //act
        Set<ConstraintViolation<RegisterUserRequestDTO>> violations = validator.validate(dto);

        //assert
        assertTrue(violations.isEmpty());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "  "})
    @DisplayName("Should Fail When Email Is Blank")
    void shouldFailWhenEmailIsBlank(String blankEmail){
        //arrange
        RegisterUserRequestDTO dto = new RegisterUserRequestDTO(
                blankEmail,
                "Strong@123"
        );

        //act
        Set<ConstraintViolation<RegisterUserRequestDTO>> violations = validator.validate(dto);

        //assert
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v ->
                v.getPropertyPath().toString().equals("email") &&
                v.getMessage().equals("Email is required")
                ));
    }

    @ParameterizedTest
    @ValueSource(strings = {"invalid-email", "user@", "@domain.com", "user@domain", "user name@domain.com"})
    @DisplayName("Should Fail When Email Is Invalid")
    void shouldFailWhenEmailIsInvalid(String invalidEmail){
        //arrange
        RegisterUserRequestDTO dto = new RegisterUserRequestDTO(
                invalidEmail,
                "Strong@123"
        );

        //act
        Set<ConstraintViolation<RegisterUserRequestDTO>> validations = validator.validate(dto);

        //assert
        assertFalse(validations.isEmpty());
        assertTrue(validations.stream().anyMatch(v ->
                v.getPropertyPath().toString().equals("email") &&
                v.getMessage().equals("Please provide a valid email address")
                ));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "  "})
    @DisplayName("Should Fail When Password Is Blank")
    void shouldFailWhenPasswordIsBlank(String blankPassword){
        //arrange
        RegisterUserRequestDTO dto = new RegisterUserRequestDTO(
                "user@example.com",
                blankPassword
        );

        //act
        Set<ConstraintViolation<RegisterUserRequestDTO>> validations = validator.validate(dto);

        //assert
        assertFalse(validations.isEmpty());
        assertTrue(validations.stream().anyMatch(v ->
                v.getPropertyPath().toString().equals("password") &&
                v.getMessage().equals("Password is required")
                ));
    }

    @ParameterizedTest
    @ValueSource(strings = {"Short@1", "nouppercase@1", "NoSpecial123"})
    @DisplayName("Should Fail When Password Is Invalid")
    void shouldFailWhenPasswordIsInvalid(String invalidPassword){
        //arrange
        RegisterUserRequestDTO dto = new RegisterUserRequestDTO(
                "user@example.com",
                invalidPassword
        );

        //act
        Set<ConstraintViolation<RegisterUserRequestDTO>> validations = validator.validate(dto);

        //assert
        assertFalse(validations.isEmpty());
        assertTrue(validations.stream().anyMatch(v ->
                v.getPropertyPath().toString().equals("password") &&
                v.getMessage().equals("Password must be at least 8 characters long and include at least one uppercase letter and one special character")
                ));
    }
}