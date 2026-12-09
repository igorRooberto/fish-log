package com.example.igor.fish_log.application.usecases.fishing_trip;

import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import com.example.igor.fish_log.application.repository.FishingTripRepository;
import com.example.igor.fish_log.shared.exception.custom.ForbiddenException;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DeleteFishingTripUseCase {

    private final FishingTripRepository fishingTripRepository;

    public void execute(Long userId,Long fishingTripId){

        FishingTrip fishingTrip = fishingTripRepository.findById(fishingTripId)
                .orElseThrow(() -> new NotFoundException("Fishing trip not found"));

        if (!Objects.equals(userId, fishingTrip.getUser().getId())) {
            throw new ForbiddenException("You do not have permission to delete this fishing trip");
        }

        fishingTripRepository.deleteById(fishingTrip.getId());
    }
}
