package com.example.igor.fish_log.usecases.fish_species;

import com.example.igor.fish_log.domain.dto.fish_species.request.FishSpecieResponseDTO;
import com.example.igor.fish_log.domain.entities.FishSpecies;
import com.example.igor.fish_log.exception.custom.NotFoundException;
import com.example.igor.fish_log.mapper.fish_species.FishSpeciesMapper;
import com.example.igor.fish_log.repository.FishSpeciesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindFishSpecieByIdUseCase {

    private final FishSpeciesRepository fishSpeciesRepository;

    public FishSpecieResponseDTO execute(Long fishSpecieId){
        FishSpecies fishSpecies = fishSpeciesRepository.findById(fishSpecieId)
                .orElseThrow(() -> new NotFoundException("Fish species not found"));

        return FishSpeciesMapper.toResponseDto(fishSpecies);
    }
}
