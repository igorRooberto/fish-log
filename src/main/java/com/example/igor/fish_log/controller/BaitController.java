package com.example.igor.fish_log.controller;

import com.example.igor.fish_log.domain.dto.bait.request.BaitRequestDTO;
import com.example.igor.fish_log.domain.dto.bait.response.BaitResponseDTO;
import com.example.igor.fish_log.usecases.bait.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;

@RestController
@RequestMapping("/api/v1/bait")
@RequiredArgsConstructor
@Validated
public class BaitController {

    private final CreateBaitUseCase createBaitUseCase;
    private final FindAllBaitsUseCase findAllBaitUseCase;
    private final FindBaitByIdUseCase findBaitByIdUseCase;
    private final UpdateBaitUseCase updateBaitUseCase;
    private final DeleteBaitUseCase deleteBaitUseCase;

    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody BaitRequestDTO requestDTO) {
        Long id = createBaitUseCase.execute(requestDTO);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{baitId}")
                .buildAndExpand(id)
                .toUri();

        return ResponseEntity.created(location).build();
    }

    @GetMapping
    public ResponseEntity<Page<BaitResponseDTO>> findAll(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(30) int size) {

        Page<BaitResponseDTO> baits = findAllBaitUseCase.execute(page, size);

        return ResponseEntity.ok(baits);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaitResponseDTO> findById(@PathVariable Long id) {
        BaitResponseDTO responseDTO = findBaitByIdUseCase.execute(id);

        return ResponseEntity.ok(responseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @Valid @RequestBody BaitRequestDTO requestDTO) {

        updateBaitUseCase.execute(id, requestDTO);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deleteBaitUseCase.execute(id);

        return ResponseEntity.noContent().build();
    }
}
