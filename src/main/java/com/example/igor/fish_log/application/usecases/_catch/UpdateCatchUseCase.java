package com.example.igor.fish_log.application.usecases._catch;

import com.example.igor.fish_log.application.domain.dto._catch.request.CatchRequestDTO;
import com.example.igor.fish_log.application.domain.entities.Catch;
import com.example.igor.fish_log.application.domain.entities.FishSpecies;
import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import com.example.igor.fish_log.application.repository.CatchRepository;
import com.example.igor.fish_log.application.repository.FishSpeciesRepository;
import com.example.igor.fish_log.application.repository.FishingTripRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateCatchUseCase {

    private final CatchRepository catchRepository;
    private final FishSpeciesRepository fishSpeciesRepository;
    private final FishingTripRepository fishingTripRepository;

    @Transactional
    public void execute(Long id, CatchRequestDTO requestDTO) {

        Catch fishCatch = catchRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Catch Not Found"));

        FishSpecies fishSpecies = fishSpeciesRepository
                .findById(requestDTO.fishSpeciesId())
                .orElseThrow(() -> new NotFoundException("Fish Species Not Found"));

        FishingTrip fishingTrip = fishingTripRepository
                .findById(requestDTO.fishingTripId())
                .orElseThrow(() -> new NotFoundException("Fishing Trip Not Found"));

        fishCatch.updateCatch(
                requestDTO.weight(),
                requestDTO.length(),
                requestDTO.caughtAt(),
                requestDTO.notes(),
                fishingTrip,
                fishSpecies
        );
    }
}
