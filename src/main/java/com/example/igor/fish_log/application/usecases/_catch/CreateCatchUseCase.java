package com.example.igor.fish_log.application.usecases._catch;

import com.example.igor.fish_log.application.domain.dto._catch.request.CatchRequestDTO;
import com.example.igor.fish_log.application.domain.entities.Catch;
import com.example.igor.fish_log.application.domain.entities.FishSpecies;
import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import com.example.igor.fish_log.shared.exception.custom.ForbiddenException;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import com.example.igor.fish_log.application.mapper.CatchMapper;
import com.example.igor.fish_log.application.repository.CatchRepository;
import com.example.igor.fish_log.application.repository.FishSpeciesRepository;
import com.example.igor.fish_log.application.repository.FishingTripRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class CreateCatchUseCase {

    private final CatchRepository catchRepository;
    private final FishSpeciesRepository fishSpeciesRepository;
    private final FishingTripRepository fishingTripRepository;

    public Long execute(Long userId,CatchRequestDTO requestDTO){

        FishSpecies fishSpecies = fishSpeciesRepository.findById(requestDTO.fishSpeciesId())
                .orElseThrow(() -> new NotFoundException("Fish Species Not Found"));

        FishingTrip fishingTrip = fishingTripRepository.findById(requestDTO.fishingTripId())
                .orElseThrow(() -> new NotFoundException("Fishing Trip Not Found"));

        if (!Objects.equals(userId, fishingTrip.getUser().getId())){
            throw new ForbiddenException("You do not have permission to add a catch to this fishing trip");
        }

        Catch fishCatch = CatchMapper.toEntity(requestDTO, fishingTrip, fishSpecies);

        Catch fishCatchSaved = catchRepository.save(fishCatch);

        return fishCatchSaved.getId();
    }
}
