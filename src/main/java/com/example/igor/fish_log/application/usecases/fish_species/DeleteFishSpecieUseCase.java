package com.example.igor.fish_log.application.usecases.fish_species;

import com.example.igor.fish_log.application.domain.entities.FishSpecies;
import com.example.igor.fish_log.shared.exception.custom.ConflictException;
import com.example.igor.fish_log.application.repository.CatchRepository;
import com.example.igor.fish_log.application.repository.FishSpeciesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DeleteFishSpecieUseCase {

    private final FishSpeciesRepository fishSpeciesRepository;
    private final CatchRepository catchRepository;

    public void execute(Long id){

        Optional<FishSpecies> fishSpecie = fishSpeciesRepository.findById(id);

        if(fishSpecie.isEmpty()){
            return;
        }

        if (catchRepository.existsByFishSpeciesId(id)) {
            throw new ConflictException(
                    "Cannot delete fish species with registered catches"
            );
        }

        fishSpeciesRepository.deleteById(id);
    }
}

