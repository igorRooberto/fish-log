package com.example.igor.fish_log.application.usecases.fish_species;

import com.example.igor.fish_log.application.domain.dto.fish_species.response.FishSpecieResponseDTO;
import com.example.igor.fish_log.application.domain.entities.FishSpecies;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import com.example.igor.fish_log.application.mapper.FishSpeciesMapper;
import com.example.igor.fish_log.application.repository.FishSpeciesRepository;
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
