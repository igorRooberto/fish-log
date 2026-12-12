package com.example.igor.fish_log.application.controller;

import com.example.igor.fish_log.application.domain.dto.bait.response.BaitSummaryDTO;
import com.example.igor.fish_log.application.domain.dto.fish_species.response.FishSpecieResponseDTO;
import com.example.igor.fish_log.application.domain.dto.fish_species.response.FishSpecieSummaryDTO;
import com.example.igor.fish_log.application.usecases.fish_species.FindAllFishSpeciesUseCase;
import com.example.igor.fish_log.application.usecases.fish_species.FindFishSpecieByIdUseCase;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/fish-species")
@RequiredArgsConstructor
@Validated
public class FishSpeciesController{

    private final FindFishSpecieByIdUseCase findFishSpecieByIdUseCase;
    private final FindAllFishSpeciesUseCase findAllFishSpeciesUseCase;

    @GetMapping
    public ResponseEntity<Page<FishSpecieSummaryDTO>> findAllBaits(
            @RequestParam(name = "page", defaultValue = "0") @Min(0) int page,
            @RequestParam(name = "size", defaultValue = "10") @Min(1) @Max(30) int size){
        return ResponseEntity.ok(findAllFishSpeciesUseCase.execute(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FishSpecieResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity.ok(findFishSpecieByIdUseCase.execute(id));
    }

}
