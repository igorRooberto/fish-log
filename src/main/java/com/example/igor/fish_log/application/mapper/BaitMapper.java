package com.example.igor.fish_log.application.mapper;

import com.example.igor.fish_log.application.domain.dto.bait.response.BaitResponseDTO;
import com.example.igor.fish_log.application.domain.dto.bait.response.BaitSummaryDTO;
import com.example.igor.fish_log.application.domain.entities.Bait;

public class BaitMapper {

    public static BaitSummaryDTO toSummaryDTO(Bait bait){
        return new BaitSummaryDTO(bait.getId(), bait.getName());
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
