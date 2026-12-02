package com.example.igor.fish_log.usecases.fishing_trip;

import com.example.igor.fish_log.domain.dto.fishing_trip.request.FishingTripRequestDTO;
import com.example.igor.fish_log.domain.entities.FishingTrip;
import com.example.igor.fish_log.mapper.FishingTripMapper;
import com.example.igor.fish_log.repository.FishingTripRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateFishingTripUseCase {

    private final FishingTripRepository fishingTripRepository;

    public Long execute(FishingTripRequestDTO requestDTO){

        FishingTrip fishingTrip = FishingTripMapper.toEntity(requestDTO);

        FishingTrip fishingTripSaved= fishingTripRepository.save(fishingTrip);

        return fishingTripSaved.getId();
    }

}
