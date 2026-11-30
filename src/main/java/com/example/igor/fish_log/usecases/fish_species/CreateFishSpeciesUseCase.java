package com.example.igor.fish_log.usecases.fish_species;

import com.example.igor.fish_log.domain.dto.fish_species.request.FishSpecieRequestDTO;
import com.example.igor.fish_log.domain.entities.FishSpecies;
import com.example.igor.fish_log.exception.custom.ConflictException;
import com.example.igor.fish_log.mapper.fish_species.FishSpeciesMapper;
import com.example.igor.fish_log.repository.FishSpeciesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateFishSpeciesUseCase {

    private final FishSpeciesRepository fishSpeciesRepository;

    public Long execute(FishSpecieRequestDTO requestDTO){

        if(fishSpeciesRepository.existsByCommonNameOrScientificName(
                requestDTO.commonName(),
                requestDTO.scientificName())){
            throw new ConflictException("A fish species with the provided name already exists");
        }

        FishSpecies fishSpecie = FishSpeciesMapper.toEntity(requestDTO);

        FishSpecies fishSpecieSaved = fishSpeciesRepository.save(fishSpecie);

        return fishSpecieSaved.getId();
    }
}
