package com.example.igor.fish_log.application.usecases.fishing_trip;

import com.example.igor.fish_log.application.domain.dto.fishing_trip.request.FishingTripRequestDTO;
import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import com.example.igor.fish_log.authorization.domain.entities.User;
import com.example.igor.fish_log.authorization.repositories.UserRepository;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import com.example.igor.fish_log.shared.exception.custom.UnprocessableEntityException;
import com.example.igor.fish_log.application.mapper.FishingTripMapper;
import com.example.igor.fish_log.application.repository.FishingTripRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateFishingTripUseCase {

    private final FishingTripRepository fishingTripRepository;
    private final UserRepository userRepository;

    public Long execute(Long userId ,FishingTripRequestDTO requestDTO){

        if(requestDTO.endDateTime().isBefore(requestDTO.startDateTime())){
            throw new UnprocessableEntityException("End date and time must be after start date and time");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        FishingTrip fishingTrip = FishingTripMapper.toEntity(requestDTO, user);

        FishingTrip fishingTripSaved = fishingTripRepository.save(fishingTrip);

        return fishingTripSaved.getId();
    }

}
