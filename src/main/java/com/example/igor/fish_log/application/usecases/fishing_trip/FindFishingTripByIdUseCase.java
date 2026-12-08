package com.example.igor.fish_log.application.usecases.fishing_trip;

import com.example.igor.fish_log.application.domain.dto.fishing_trip.response.FishingTripResponseDTO;
import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import com.example.igor.fish_log.application.mapper.FishingTripMapper;
import com.example.igor.fish_log.application.repository.FishingTripRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindFishingTripByIdUseCase {

    private final FishingTripRepository fishingTripRepository;

    public FishingTripResponseDTO execute(Long id){

        FishingTrip fishingTrip = fishingTripRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Fishing Trip Not Found"));

        return FishingTripMapper.toResponseDTO(fishingTrip);
    }
}
