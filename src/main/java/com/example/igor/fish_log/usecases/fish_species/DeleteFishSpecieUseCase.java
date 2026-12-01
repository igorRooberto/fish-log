package com.example.igor.fish_log.usecases.fish_species;

import com.example.igor.fish_log.domain.entities.FishSpecies;
import com.example.igor.fish_log.exception.custom.ConflictException;
import com.example.igor.fish_log.repository.CatchRepository;
import com.example.igor.fish_log.repository.FishSpeciesRepository;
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

        fishSpeciesRepository.delete(fishSpecie.get());
    }
}

