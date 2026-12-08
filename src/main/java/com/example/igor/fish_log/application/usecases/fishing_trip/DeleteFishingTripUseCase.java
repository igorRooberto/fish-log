package com.example.igor.fish_log.application.usecases.fishing_trip;

import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import com.example.igor.fish_log.application.repository.FishingTripRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DeleteFishingTripUseCase {

    private final FishingTripRepository fishingTripRepository;

    public void execute(Long id){

        Optional<FishingTrip> fishingTrip = fishingTripRepository.findById(id);

        if(fishingTrip.isEmpty()){
            return;
        }

        fishingTripRepository.deleteById(id);
    }
}
