package com.example.igor.fish_log.application.domain.dto.fishing_trip.request;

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

import java.time.LocalDate;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class UpdateFishingTripRequestDTOTest {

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
        UpdateFishingTripRequestDTO requestDTO = new UpdateFishingTripRequestDTO(
                LocalDate.of(2026, 12, 16),
                "Rio Araguaia",
                "Fishing trip with friends"
        );

        //act
        Set<ConstraintViolation<UpdateFishingTripRequestDTO>> violations = validator.validate(requestDTO);

        //assert
        assertTrue(violations.isEmpty());
    }

    @ParameterizedTest
    @NullSource
    @DisplayName("should fail validation when trip date is null")
    void shouldFailValidationWhenTripDateIsNull(LocalDate tripDate){
        //arrange
        UpdateFishingTripRequestDTO requestDTO = new UpdateFishingTripRequestDTO(
                tripDate,
                "Rio Araguaia",
                "Fishing trip with friends"
        );

        //act
        Set<ConstraintViolation<UpdateFishingTripRequestDTO>> violations = validator.validate(requestDTO);

        //assert
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v ->
                v.getPropertyPath().toString().equals("tripDate") && v.getMessage().equals("Trip Date is Required")
        ));
    }

    @ParameterizedTest
    @NullSource
    @DisplayName("should fail validation when location is blank")
    void shouldFailValidationWhenLocationIsNull(String location){
        //arrange
        UpdateFishingTripRequestDTO requestDTO = new UpdateFishingTripRequestDTO(
                LocalDate.of(2026, 12, 16),
                location,
                "Fishing trip with friends"
        );

        //act
        Set<ConstraintViolation<UpdateFishingTripRequestDTO>> violations = validator.validate(requestDTO);

        //assert
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v ->
                v.getPropertyPath().toString().equals("location") && v.getMessage().equals("Location is required")
        ));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "  "})
    @DisplayName("should fail validation when location is blank")
    void shouldFailValidationWhenLocationIsBlank(String location){
        //arrange
        UpdateFishingTripRequestDTO requestDTO = new UpdateFishingTripRequestDTO(
                LocalDate.of(2026, 12, 16),
                location,
                "Fishing trip with friends"
        );

        //act
        Set<ConstraintViolation<UpdateFishingTripRequestDTO>> violations = validator.validate(requestDTO);

        //assert
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v ->
                v.getPropertyPath().toString().equals("location") && v.getMessage().equals("Location is required")
        ));
    }
}