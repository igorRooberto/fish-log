package com.example.igor.fish_log.application.usecases._catch;

import com.example.igor.fish_log.application.domain.dto._catch.request.UpdateCatchRequestDTO;
import com.example.igor.fish_log.application.domain.entities.Catch;
import com.example.igor.fish_log.application.domain.entities.FishSpecies;
import com.example.igor.fish_log.shared.exception.custom.ForbiddenException;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import com.example.igor.fish_log.application.repository.CatchRepository;
import com.example.igor.fish_log.application.repository.FishSpeciesRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateCatchUseCase {

    private final CatchRepository catchRepository;
    private final FishSpeciesRepository fishSpeciesRepository;

    @Transactional
    public void execute(Long userId, Long catchId, UpdateCatchRequestDTO requestDTO) {

        Catch fishCatch = catchRepository.findById(catchId)
                .orElseThrow(() -> new NotFoundException("Catch Not Found"));

        if(!catchRepository.existsByIdAndFishingTripUserId(catchId, userId)){
            throw new ForbiddenException("You do not have permission to update this catch");
        }

        FishSpecies fishSpecies = fishSpeciesRepository
                .findById(requestDTO.fishSpeciesId())
                .orElseThrow(() -> new NotFoundException("Fish Species Not Found"));

        fishCatch.updateCatch(
                requestDTO.weight(),
                requestDTO.length(),
                requestDTO.caughtAt(),
                requestDTO.notes(),
                fishSpecies
        );
    }
}
