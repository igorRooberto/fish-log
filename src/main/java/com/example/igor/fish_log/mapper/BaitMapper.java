package com.example.igor.fish_log.mapper;

import com.example.igor.fish_log.domain.dto.bait.request.BaitRequestDTO;
import com.example.igor.fish_log.domain.dto.bait.response.BaitResponseDTO;
import com.example.igor.fish_log.domain.entities.Bait;

public class BaitMapper {

    public static Bait toEntity(BaitRequestDTO requestDTO){
        return Bait.builder()
                .name(requestDTO.name())
                .type(requestDTO.type())
                .description(requestDTO.description())
                .build();
    }

    public static BaitResponseDTO toResponseDTO(Bait bait){
        return BaitResponseDTO.builder()
                .id(bait.getId())
                .name(bait.getName())
                .type(bait.getType())
                .description(bait.getDescription())
                .build();
    }
}
