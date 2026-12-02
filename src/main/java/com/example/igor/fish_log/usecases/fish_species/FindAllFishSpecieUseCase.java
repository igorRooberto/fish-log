package com.example.igor.fish_log.usecases.fish_species;

import com.example.igor.fish_log.domain.dto.fish_species.response.FishSpecieResponseDTO;
import com.example.igor.fish_log.repository.FishSpeciesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindAllFishSpecieUseCase {

    private final FishSpeciesRepository fishSpeciesRepository;

    public Page<FishSpecieResponseDTO> execute(int page, int size){

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").ascending()
        );

        return fishSpeciesRepository.findAll(pageable).map(s -> new FishSpecieResponseDTO(
                s.getCommonName(),
                s.getScientificName(),
                s.getDescription()));
    }
}
