package com.example.igor.fish_log.application.controller;

import com.example.igor.fish_log.application.domain.dto.fish_species.response.FishSpecieResponseDTO;
import com.example.igor.fish_log.application.usecases.fish_species.FindFishSpecieByIdUseCase;
import com.example.igor.fish_log.usecases.fish_species.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/fish-species")
@RequiredArgsConstructor
@Validated
public class FishSpeciesController{

    private final FindFishSpecieByIdUseCase findFishSpecieByIdUseCase;

    @GetMapping("/{id}")
    public ResponseEntity<FishSpecieResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity.ok(findFishSpecieByIdUseCase.execute(id));
    }

}
