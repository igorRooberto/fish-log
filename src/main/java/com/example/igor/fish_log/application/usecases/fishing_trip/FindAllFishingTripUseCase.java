package com.example.igor.fish_log.application.usecases.fishing_trip;

import com.example.igor.fish_log.application.domain.dto.fishing_trip.response.FishingTripSummaryDTO;
import com.example.igor.fish_log.application.mapper.FishingTripMapper;
import com.example.igor.fish_log.application.repository.FishingTripRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindAllFishingTripUseCase {

    private final FishingTripRepository fishingTripRepository;

    public Page<FishingTripSummaryDTO> execute(Long userId, int page, int size){
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("startDateTime").descending()
        );

        return fishingTripRepository.findByUser_Id(userId, pageable).map(FishingTripMapper::toSummary);
    }
}
