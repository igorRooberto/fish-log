package com.example.igor.fish_log.application.usecases.fishing_trip;

import com.example.igor.fish_log.application.domain.dto.fishing_trip.request.FishingTripRequestDTO;
import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import com.example.igor.fish_log.shared.exception.custom.UnprocessableEntityException;
import com.example.igor.fish_log.application.repository.FishingTripRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateFishingTripUseCase {

    private final FishingTripRepository fishingTripRepository;

    @Transactional
    public void execute(Long id, FishingTripRequestDTO requestDTO){

        if(requestDTO.endDateTime().isBefore(requestDTO.startDateTime())){
            throw new UnprocessableEntityException("End date and time must be after start date and time");
        }

        FishingTrip fishingTrip = fishingTripRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Fishing Trip Not Found"));

        fishingTrip.updateFishingTrip(requestDTO.startDateTime(), requestDTO.endDateTime(), requestDTO.location(), requestDTO.notes());
    }

}
