package com.example.igor.fish_log.controller;

import com.example.igor.fish_log.domain.dto.fish_species.request.FishSpecieRequestDTO;
import com.example.igor.fish_log.domain.dto.fish_species.request.FishSpecieResponseDTO;
import com.example.igor.fish_log.usecases.fish_species.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/fish-species")
@RequiredArgsConstructor
public class FishSpeciesController{

    private final CreateFishSpeciesUseCase createFishSpeciesUseCase;
    private final FindAllFishSpecieUseCase findAllFishSpecieUseCase;
    private final FindFishSpecieByIdUseCase findFishSpecieByIdUseCase;
    private final UpdateFishSpecieUseCase updateFishSpecieUseCase;
    private final DeleteFishSpecieUseCase deleteFishSpecieUseCase;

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

    @GetMapping
    public ResponseEntity<Page<FishSpecieResponseDTO>> findAllFishSpecies(
            @RequestParam(name = "page", defaultValue = "0")
            int page,

            @RequestParam(name = "size", defaultValue = "10") @Min(1) @Max(30)
            int size
    ){
        return ResponseEntity.ok(findAllFishSpecieUseCase.execute(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FishSpecieResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity.ok(findFishSpecieByIdUseCase.execute(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateFishSpecie(@RequestBody @Valid FishSpecieRequestDTO requestDTO,
                                                 @PathVariable Long id){
        updateFishSpecieUseCase.execute(id, requestDTO);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFishSpecie(@PathVariable Long id){
        deleteFishSpecieUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }

}
