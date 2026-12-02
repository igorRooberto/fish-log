package com.example.igor.fish_log.usecases.fishing_trip;

import com.example.igor.fish_log.domain.dto.fishing_trip.response.FishingTripResponseDTO;
import com.example.igor.fish_log.mapper.FishingTripMapper;
import com.example.igor.fish_log.repository.FishingTripRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindAllFishingTripsUseCase {

    private final FishingTripRepository fishingTripRepository;

    public Page<FishingTripResponseDTO> execute(int page, int size){

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").ascending()
        );

        return fishingTripRepository.findAll(pageable).map(FishingTripMapper::toResponseDTO);
    }
}
