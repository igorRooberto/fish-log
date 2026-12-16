package com.example.igor.fish_log.application.usecases.fishing_trip;

import com.example.igor.fish_log.application.domain.dto.fishing_trip.request.UpdateFishingTripRequestDTO;
import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import com.example.igor.fish_log.shared.exception.custom.ForbiddenException;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import com.example.igor.fish_log.shared.exception.custom.UnprocessableEntityException;
import com.example.igor.fish_log.application.repository.FishingTripRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class  UpdateFishingTripUseCase {

    private final FishingTripRepository fishingTripRepository;

    @Transactional
    public void execute(Long userId,Long fishingTripId, UpdateFishingTripRequestDTO requestDTO){

        if(requestDTO.tripDate().isBefore(LocalDate.now())){
            throw new UnprocessableEntityException("Trip date cannot be in the past");
        }

        FishingTrip fishingTrip = fishingTripRepository.findById(fishingTripId)
                .orElseThrow(() -> new NotFoundException("Fishing Trip Not Found"));

        if (!Objects.equals(userId, fishingTrip.getUser().getId())) {
            throw new ForbiddenException("You do not have permission to update this fishing trip");
        }

        fishingTrip.updateFishingTrip(requestDTO.tripDate(), requestDTO.location(), requestDTO.notes());
    }

}
