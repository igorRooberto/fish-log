package com.example.igor.fish_log.application.domain.dto._catch.request;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class CatchRequestDTOTest {

    private static Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    @DisplayName("should pass validation when all fields are valid")
    void shouldPassValidationWhenAllFieldsAreValid(){
        //arrange
        CatchRequestDTO requestDTO = new CatchRequestDTO(
                new BigDecimal("2.5"),
                new BigDecimal("40.0"),
                LocalDateTime.of(2026, 12, 16, 10, 0),
                "Caught near the riverbank",
                1L,
                2L
        );

        //act
        Set<ConstraintViolation<CatchRequestDTO>> violations = validator.validate(requestDTO);

        //assert
        assertTrue(violations.isEmpty());
    }

    @ParameterizedTest
    @NullSource
    @DisplayName("Should fail validation when weight is null")
    void shouldFailValidationWhenWeightIsNull(BigDecimal weight){
        //arrange
        CatchRequestDTO requestDTO = new CatchRequestDTO(
                weight,
                new BigDecimal("40.0"),
                LocalDateTime.of(2026, 12, 16, 10, 0),
                "Caught near the riverbank",
                1L,
                2L
        );

        //act
        Set<ConstraintViolation<CatchRequestDTO>> violations = validator.validate(requestDTO);

        //assert
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v ->
                v.getPropertyPath().toString().equals("weight") &&
                v.getMessage().equals("Weight is required")
                ));
    }

    @ParameterizedTest
    @ValueSource(strings = {"0.0", "-10.5"})
    @DisplayName("Should Fail Validation When Weight Is Zero Or Negative")
    void shouldFailValidationWhenWeightIsZeroOrNegative(BigDecimal weight){
        //arrange
        CatchRequestDTO requestDTO = new CatchRequestDTO(
                weight,
                new BigDecimal("40.0"),
                LocalDateTime.of(2026, 12, 16, 10, 0),
                "Caught near the riverbank",
                1L,
                2L
        );

        //act
        Set<ConstraintViolation<CatchRequestDTO>> violations = validator.validate(requestDTO);

        //assert
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v ->
                v.getPropertyPath().toString().equals("weight") &&
                        v.getMessage().equals("Weight must be greater than zero")
        ));
    }

    @ParameterizedTest
    @NullSource
    @DisplayName("Should fail validation when Length is null")
    void shouldFailValidationWhenLengthIsNull(BigDecimal length){
        //arrange
        CatchRequestDTO requestDTO = new CatchRequestDTO(
                new BigDecimal("2.5"),
                length,
                LocalDateTime.of(2026, 12, 16, 10, 0),
                "Caught near the riverbank",
                1L,
                2L
        );

        //act
        Set<ConstraintViolation<CatchRequestDTO>> violations = validator.validate(requestDTO);

        //assert
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v ->
                v.getPropertyPath().toString().equals("length") &&
                        v.getMessage().equals("Length is required")
        ));
    }

    @ParameterizedTest
    @ValueSource(strings = {"0.0", "-10.5"})
    @DisplayName("Should Fail Validation When Length Is Zero Or Negative")
    void shouldFailValidationWhenLengthIsZeroOrNegative(BigDecimal length){
        //arrange
        CatchRequestDTO requestDTO = new CatchRequestDTO(
                new BigDecimal("2.5"),
                length,
                LocalDateTime.of(2026, 12, 16, 10, 0),
                "Caught near the riverbank",
                1L,
                2L
        );

        //act
        Set<ConstraintViolation<CatchRequestDTO>> violations = validator.validate(requestDTO);

        //assert
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v ->
                v.getPropertyPath().toString().equals("length") &&
                        v.getMessage().equals("Length must be greater than zero")
        ));
    }

    @ParameterizedTest
    @NullSource
    @DisplayName("Should Fail Validation When Caught At Is Null")
    void shouldFailValidationWhenCaughtAtIsNull(LocalDateTime caughtAt){
        //arrange
        CatchRequestDTO requestDTO = new CatchRequestDTO(
                new BigDecimal("2.5"),
                new BigDecimal("40.0"),
                caughtAt,
                "Caught near the riverbank",
                1L,
                2L
        );

        //act
        Set<ConstraintViolation<CatchRequestDTO>> violations = validator.validate(requestDTO);

        //assert
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v ->
                v.getPropertyPath().toString().equals("caughtAt") &&
                        v.getMessage().equals("Capture date and time is required")));
    }

    @ParameterizedTest
    @NullSource
    @DisplayName("Should Fail Validation When FishingTripId Is Null")
    void shouldFailValidationWhenFishingTripIdIsNull(Long fishingTripId){
        //arrange
        CatchRequestDTO requestDTO = new CatchRequestDTO(
                new BigDecimal("2.5"),
                new BigDecimal("40.0"),
                LocalDateTime.of(2026, 12, 16, 10, 0),
                "Caught near the riverbank",
                fishingTripId,
                2L
        );

        //act
        Set<ConstraintViolation<CatchRequestDTO>> violations = validator.validate(requestDTO);

        //assert
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v ->
                v.getPropertyPath().toString().equals("fishingTripId") &&
                        v.getMessage().equals("Fishing trip ID is required")
        ));
    }

    @ParameterizedTest
    @NullSource
    @DisplayName("Should Fail Validation When FishSpecieId At Is Null")
    void shouldFailValidationWhenFishSpeciesIdIsNull(Long fishSpecieId){
        //arrange
        CatchRequestDTO requestDTO = new CatchRequestDTO(
                new BigDecimal("2.5"),
                new BigDecimal("40.0"),
                LocalDateTime.of(2026, 12, 16, 10, 0),
                "Caught near the riverbank",
                1L,
                fishSpecieId
        );

        //act
        Set<ConstraintViolation<CatchRequestDTO>> violations = validator.validate(requestDTO);

        //assert
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v ->
                v.getPropertyPath().toString().equals("fishSpeciesId") &&
                        v.getMessage().equals("Fish species ID is required")
        ));
    }
}