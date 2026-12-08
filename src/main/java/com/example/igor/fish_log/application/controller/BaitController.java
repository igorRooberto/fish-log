package com.example.igor.fish_log.application.controller;

import com.example.igor.fish_log.application.domain.dto.bait.response.BaitResponseDTO;
import com.example.igor.fish_log.application.usecases.bait.FindBaitByIdUseCase;
import com.example.igor.fish_log.usecases.bait.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/bait")
@RequiredArgsConstructor
@Validated
public class BaitController {

    private final FindBaitByIdUseCase findBaitByIdUseCase;

    @GetMapping("/{id}")
    public ResponseEntity<BaitResponseDTO> findById(@PathVariable Long id) {
        BaitResponseDTO responseDTO = findBaitByIdUseCase.execute(id);

        return ResponseEntity.ok(responseDTO);
    }

}
