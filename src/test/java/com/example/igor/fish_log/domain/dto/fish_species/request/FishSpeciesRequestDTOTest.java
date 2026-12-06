package com.example.igor.fish_log.domain.dto.fish_species.request;

import com.example.igor.fish_log.domain.dto.fish_species.request.FishSpecieRequestDTO;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Set;
import java.util.stream.Collectors;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FishSpeciesRequestDTOTest {

    private Validator validator;

    @BeforeEach
    void setUp(){
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    @DisplayName("Should detect validation errors when fields are blank")
    void shouldDetectValidationErrorsWhenFieldsAreBlank() {

        FishSpecieRequestDTO request = new FishSpecieRequestDTO(
                "",
                "",
                ""
        );

        Set<ConstraintViolation<FishSpecieRequestDTO>> violations =
                validator.validate(request);

        assertEquals(3, violations.size());

        Set<String> messages = violations.stream().map(ConstraintViolation::getMessage).collect(Collectors.toSet());

        assertTrue(messages.contains("Common name is required"));
        assertTrue(messages.contains("Scientific name is required"));
        assertTrue(messages.contains("Species description is required"));
    }
}
