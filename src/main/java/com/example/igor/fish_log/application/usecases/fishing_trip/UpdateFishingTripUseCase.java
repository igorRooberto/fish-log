package com.example.igor.fish_log.application.usecases.fishing_trip;

import com.example.igor.fish_log.application.domain.dto.fishing_trip.request.FishingTripRequestDTO;
import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import com.example.igor.fish_log.shared.exception.custom.ForbiddenException;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import com.example.igor.fish_log.shared.exception.custom.UnprocessableEntityException;
import com.example.igor.fish_log.application.repository.FishingTripRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class UpdateFishingTripUseCase {

    private final FishingTripRepository fishingTripRepository;

    @Transactional
    public void execute(Long userId,Long fishingTripId, FishingTripRequestDTO requestDTO){

        if(requestDTO.endDateTime().isBefore(requestDTO.startDateTime())){
            throw new UnprocessableEntityException("End date and time must be after start date and time");
        }

        FishingTrip fishingTrip = fishingTripRepository.findById(fishingTripId)
                .orElseThrow(() -> new NotFoundException("Fishing Trip Not Found"));

        if (!Objects.equals(userId, fishingTrip.getUser().getId())) {
            throw new ForbiddenException("You do not have permission to update this fishing trip");
        }

        fishingTrip.updateFishingTrip(requestDTO.startDateTime(), requestDTO.endDateTime(), requestDTO.location(), requestDTO.notes());
    }

}
