package com.example.igor.fish_log.usecases.fish_species;

import com.example.igor.fish_log.domain.dto.fish_species.request.FishSpecieRequestDTO;
import com.example.igor.fish_log.domain.entities.FishSpecies;
import com.example.igor.fish_log.exception.custom.ConflictException;
import com.example.igor.fish_log.mapper.FishSpeciesMapper;
import com.example.igor.fish_log.repository.FishSpeciesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateFishSpeciesUseCase {

    private final FishSpeciesRepository fishSpeciesRepository;

    public Long execute(FishSpecieRequestDTO requestDTO){

        if(fishSpeciesRepository.existsByCommonName(requestDTO.commonName())){
            throw new ConflictException("A fish species with the common name already exists");
        }

        if(fishSpeciesRepository.existsByScientificName(requestDTO.scientificName())){
            throw new ConflictException("A fish species with the scientific name already exists");
        }

        FishSpecies fishSpecie = FishSpeciesMapper.toEntity(requestDTO);

        FishSpecies fishSpecieSaved = fishSpeciesRepository.save(fishSpecie);

        return fishSpecieSaved.getId();
    }
}
