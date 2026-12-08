package com.example.igor.fish_log.application.controller;

import com.example.igor.fish_log.application.domain.dto.fishing_trip.request.FishingTripRequestDTO;
import com.example.igor.fish_log.application.domain.dto.fishing_trip.response.FishingTripResponseDTO;
import com.example.igor.fish_log.application.usecases.fishing_trip.CreateFishingTripUseCase;
import com.example.igor.fish_log.application.usecases.fishing_trip.DeleteFishingTripUseCase;
import com.example.igor.fish_log.application.usecases.fishing_trip.FindFishingTripByIdUseCase;
import com.example.igor.fish_log.application.usecases.fishing_trip.UpdateFishingTripUseCase;
import com.example.igor.fish_log.usecases.fishing_trip.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/fishing-trip")
@RequiredArgsConstructor
@Validated
public class FishingTripController {

    private final CreateFishingTripUseCase createFishingTripUseCase;
    private final DeleteFishingTripUseCase deleteFishingTripUseCase;
    private final FindFishingTripByIdUseCase findFishingTripByIdUseCase;
    private final UpdateFishingTripUseCase updateFishingTripUseCase;

    @PostMapping
    public ResponseEntity<Void> createFishingTrip(@RequestBody @Valid FishingTripRequestDTO requestDTO){
        Long fishingTripId = createFishingTripUseCase.execute(requestDTO);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{fishingTripId}")
                .buildAndExpand(fishingTripId)
                .toUri();

        return ResponseEntity.created(location).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FishingTripResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(findFishingTripByIdUseCase.execute(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateFishingTrip(@RequestBody @Valid FishingTripRequestDTO requestDTO, @PathVariable Long id) {
        updateFishingTripUseCase.execute(id, requestDTO);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFishingTrip(@PathVariable Long id) {
        deleteFishingTripUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }


}
