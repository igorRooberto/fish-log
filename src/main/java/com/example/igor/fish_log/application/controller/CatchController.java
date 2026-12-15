package com.example.igor.fish_log.application.controller;

import com.example.igor.fish_log.application.domain.dto._catch.request.CatchRequestDTO;
import com.example.igor.fish_log.application.domain.dto._catch.request.UpdateCatchRequestDTO;
import com.example.igor.fish_log.application.usecases._catch.CreateCatchUseCase;
import com.example.igor.fish_log.application.usecases._catch.DeleteCatchUseCase;
import com.example.igor.fish_log.application.usecases._catch.UpdateCatchUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/fishing-trips/{tripId}/catches")
@RequiredArgsConstructor
@Validated
public class CatchController {

    private final CreateCatchUseCase createCatchUseCase;
    private final UpdateCatchUseCase updateCatchUseCase;
    private final DeleteCatchUseCase deleteCatchUseCase;

    @PostMapping
    public ResponseEntity<Void> create(
            @AuthenticationPrincipal String userId,
            @RequestBody @Valid CatchRequestDTO requestDTO) {
        Long id = createCatchUseCase.execute(Long.valueOf(userId) ,requestDTO);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{catchId}")
                .buildAndExpand(id)
                .toUri();

        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{catchId}")
    public ResponseEntity<Void> update(
            @AuthenticationPrincipal String userId,
            @PathVariable Long tripId,
            @PathVariable Long catchId,
            @Valid @RequestBody UpdateCatchRequestDTO requestDTO) {

        updateCatchUseCase.execute(Long.valueOf(userId),tripId,catchId, requestDTO);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{catchId}")
    public ResponseEntity<Void> delete(
            @AuthenticationPrincipal String userId,
            @PathVariable Long tripId,
            @PathVariable Long catchId) {
        deleteCatchUseCase.execute(Long.valueOf(userId),tripId,catchId);

        return ResponseEntity.noContent().build();
    }
}
