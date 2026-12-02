package com.example.igor.fish_log.usecases.fishing_trip;

import com.example.igor.fish_log.domain.dto.fishing_trip.response.FishingTripResponseDTO;
import com.example.igor.fish_log.domain.entities.FishingTrip;
import com.example.igor.fish_log.exception.custom.NotFoundException;
import com.example.igor.fish_log.mapper.FishingTripMapper;
import com.example.igor.fish_log.repository.FishingTripRepository;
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
