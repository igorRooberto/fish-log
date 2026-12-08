package com.example.igor.fish_log.application.usecases.fish_species;

import com.example.igor.fish_log.application.domain.entities.FishSpecies;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import com.example.igor.fish_log.application.repository.FishSpeciesRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateFishSpecieUseCase {

    private final FishSpeciesRepository fishSpeciesRepository;

    @Transactional
    public void execute(Long id, FishSpecieRequestDTO requestDTO){
        FishSpecies fishSpecie = fishSpeciesRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("Fish species not found"));

        fishSpecie.updateFishSpecie(
                requestDTO.commonName(),
                requestDTO.scientificName(),
                requestDTO.description());
    }

}
