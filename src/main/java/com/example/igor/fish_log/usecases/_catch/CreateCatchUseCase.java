package com.example.igor.fish_log.usecases._catch;

import com.example.igor.fish_log.domain.dto._catch.request.CatchRequestDTO;
import com.example.igor.fish_log.domain.entities.Catch;
import com.example.igor.fish_log.domain.entities.FishSpecies;
import com.example.igor.fish_log.domain.entities.FishingTrip;
import com.example.igor.fish_log.exception.custom.NotFoundException;
import com.example.igor.fish_log.mapper.CatchMapper;
import com.example.igor.fish_log.repository.CatchRepository;
import com.example.igor.fish_log.repository.FishSpeciesRepository;
import com.example.igor.fish_log.repository.FishingTripRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateCatchUseCase {

    private final CatchRepository catchRepository;
    private final FishSpeciesRepository fishSpeciesRepository;
    private final FishingTripRepository fishingTripRepository;

    public Long execute(CatchRequestDTO requestDTO){

        FishSpecies fishSpecies = fishSpeciesRepository.findById(requestDTO.fishSpeciesId())
                .orElseThrow(() -> new NotFoundException("Fish Species Not Found"));

        FishingTrip fishingTrip = fishingTripRepository.findById(requestDTO.fishingTripId())
                .orElseThrow(() -> new NotFoundException("Fishing Trip Not Found"));

        Catch fishCatch = CatchMapper.toEntity(requestDTO, fishingTrip, fishSpecies);

        Catch fishCatchSaved = catchRepository.save(fishCatch);

        return fishCatchSaved.getId();
    }
}
