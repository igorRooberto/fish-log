package com.example.igor.fish_log.application.controller;

import com.example.igor.fish_log.application.domain.dto.bait.response.BaitResponseDTO;
import com.example.igor.fish_log.application.domain.dto.bait.response.BaitSummaryDTO;
import com.example.igor.fish_log.application.usecases.bait.FindAllBaitsUseCase;
import com.example.igor.fish_log.application.usecases.bait.FindBaitByIdUseCase;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/baits")
@RequiredArgsConstructor
public class BaitController {

    private final FindAllBaitsUseCase findAllBaitsUseCase;
    private final FindBaitByIdUseCase findBaitByIdUseCase;

    @GetMapping
    public ResponseEntity<Page<BaitSummaryDTO>> findAllBaits(
            @RequestParam(name = "page", defaultValue = "0") @Min(0) int page,
            @RequestParam(name = "size", defaultValue = "10") @Min(1) @Max(30) int size){
        return ResponseEntity.ok(findAllBaitsUseCase.execute(page, size));
    }

    @GetMapping("/{baitId}")
    public ResponseEntity<BaitResponseDTO> findById(@PathVariable Long baitId) {
        BaitResponseDTO responseDTO = findBaitByIdUseCase.execute(baitId);

        return ResponseEntity.ok(responseDTO);
    }

}
