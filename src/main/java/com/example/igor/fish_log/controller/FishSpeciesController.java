package com.example.igor.fish_log.controller;

import com.example.igor.fish_log.domain.dto.fish_species.request.FishSpecieRequestDTO;
import com.example.igor.fish_log.usecases.fish_species.CreateFishSpeciesUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/fish-species")
@RequiredArgsConstructor
public class FishSpeciesController{

    private final CreateFishSpeciesUseCase createFishSpeciesUseCase;

    @PostMapping
    public ResponseEntity<Void> createFishSpecies(@RequestBody @Valid FishSpecieRequestDTO requestDTO){
        Long fishSpeciesId = createFishSpeciesUseCase.execute(requestDTO);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{fishSpeciesId}")
                .buildAndExpand(fishSpeciesId)
                .toUri();

        return ResponseEntity.created(location).build();
    }
}
