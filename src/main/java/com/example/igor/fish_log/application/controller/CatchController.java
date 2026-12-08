package com.example.igor.fish_log.application.controller;

import com.example.igor.fish_log.application.domain.dto._catch.request.CatchRequestDTO;
import com.example.igor.fish_log.application.usecases._catch.CreateCatchUseCase;
import com.example.igor.fish_log.application.usecases._catch.DeleteCatchUseCase;
import com.example.igor.fish_log.application.usecases._catch.UpdateCatchUseCase;
import com.example.igor.fish_log.usecases._catch.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/catch")
@RequiredArgsConstructor
@Validated
public class CatchController {

    private final CreateCatchUseCase createCatchUseCase;
    private final UpdateCatchUseCase updateCatchUseCase;
    private final DeleteCatchUseCase deleteCatchUseCase;

    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody CatchRequestDTO requestDTO) {
        Long id = createCatchUseCase.execute(requestDTO);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{catchId}")
                .buildAndExpand(id)
                .toUri();

        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @Valid @RequestBody CatchRequestDTO requestDTO) {

        updateCatchUseCase.execute(id, requestDTO);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deleteCatchUseCase.execute(id);

        return ResponseEntity.noContent().build();
    }
}
