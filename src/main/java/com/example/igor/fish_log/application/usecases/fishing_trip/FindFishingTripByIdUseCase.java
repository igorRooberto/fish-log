package com.example.igor.fish_log.application.usecases.fishing_trip;

import com.example.igor.fish_log.application.domain.dto.fishing_trip.response.FishingTripResponseDTO;
import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import com.example.igor.fish_log.shared.exception.custom.ForbiddenException;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import com.example.igor.fish_log.application.mapper.FishingTripMapper;
import com.example.igor.fish_log.application.repository.FishingTripRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class FindFishingTripByIdUseCase {

    private final FishingTripRepository fishingTripRepository;

    public FishingTripResponseDTO execute(Long userId,Long fishingTripId){

        FishingTrip fishingTrip = fishingTripRepository.findByIdWithCatches(fishingTripId)
                .orElseThrow(() -> new NotFoundException("Fishing Trip Not Found"));

        if (!Objects.equals(userId, fishingTrip.getUser().getId())) {
            throw new ForbiddenException("You do not have permission to access this fishing trip");
        }

        return FishingTripMapper.toResponseDTO(fishingTrip);
    }
}
