package com.example.igor.fish_log.application.controller;

import com.example.igor.fish_log.application.domain.dto.fishing_trip.request.FishingTripRequestDTO;
import com.example.igor.fish_log.application.domain.dto.fishing_trip.request.UpdateFishingTripRequestDTO;
import com.example.igor.fish_log.application.domain.dto.fishing_trip.response.FishingTripResponseDTO;
import com.example.igor.fish_log.application.domain.dto.fishing_trip.response.FishingTripSummaryDTO;
import com.example.igor.fish_log.application.usecases.fishing_trip.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;

@RestController
@RequestMapping("/api/v1/fishing-trips")
@RequiredArgsConstructor
@Validated
public class FishingTripController {

    private final CreateFishingTripUseCase createFishingTripUseCase;
    private final DeleteFishingTripUseCase deleteFishingTripUseCase;
    private final FindAllFishingTripUseCase findAllFishingTripUseCase;
    private final FindFishingTripByIdUseCase findFishingTripByIdUseCase;
    private final UpdateFishingTripUseCase updateFishingTripUseCase;

    @PostMapping
    public ResponseEntity<Void> createFishingTrip(
            @AuthenticationPrincipal String userId,
            @RequestBody @Valid FishingTripRequestDTO requestDTO){
        Long fishingTripId = createFishingTripUseCase.execute(Long.valueOf(userId),requestDTO);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{fishingTripId}")
                .buildAndExpand(fishingTripId)
                .toUri();

        return ResponseEntity.created(location).build();
    }

    @GetMapping
    public ResponseEntity<Page<FishingTripSummaryDTO>> findAll(
            @AuthenticationPrincipal String userId,
            @RequestParam(name = "page", defaultValue = "0") @Min(0) int page,
            @RequestParam(name = "size", defaultValue = "10") @Min(1) @Max(30) int size
    ){
        return ResponseEntity.ok(findAllFishingTripUseCase.execute(Long.valueOf(userId), page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FishingTripResponseDTO> findById(
            @AuthenticationPrincipal String userId,
            @PathVariable Long id) {
        return ResponseEntity.ok(findFishingTripByIdUseCase.execute(Long.valueOf(userId), id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateFishingTrip(
            @AuthenticationPrincipal String userId,
            @RequestBody @Valid UpdateFishingTripRequestDTO requestDTO,
            @PathVariable Long id) {
        updateFishingTripUseCase.execute(Long.valueOf(userId),id, requestDTO);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFishingTrip(
            @AuthenticationPrincipal String userId,
            @PathVariable Long id) {
        deleteFishingTripUseCase.execute(Long.valueOf(userId),id);
        return ResponseEntity.noContent().build();
    }


}
