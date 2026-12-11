package com.example.igor.fish_log.application.usecases.fish_species;

import com.example.igor.fish_log.application.domain.dto.fish_species.response.FishSpecieSummaryDTO;
import com.example.igor.fish_log.application.mapper.FishSpeciesMapper;
import com.example.igor.fish_log.application.repository.FishSpeciesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindAllFishSpeciesUseCase {

    private final FishSpeciesRepository fishSpeciesRepository;

    public Page<FishSpecieSummaryDTO> execute(int page, int size){
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").ascending()
        );

        return fishSpeciesRepository.findAll(pageable).map(FishSpeciesMapper::toSummaryDTO);
    }
}
