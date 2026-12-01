package com.example.igor.fish_log.usecases.fish_species;

import com.example.igor.fish_log.domain.entities.FishSpecies;
import com.example.igor.fish_log.repository.FishSpeciesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DeleteFishSpecieUseCase {

    private final FishSpeciesRepository fishSpeciesRepository;

    public void execute(Long id){

        Optional<FishSpecies> fishSpecie = fishSpeciesRepository.findById(id);

        if(fishSpecie.isEmpty()){
            return;
        }

        fishSpeciesRepository.delete(fishSpecie.get());
    }
}

