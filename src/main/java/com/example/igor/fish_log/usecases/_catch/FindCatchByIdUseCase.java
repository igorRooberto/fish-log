package com.example.igor.fish_log.usecases._catch;

import com.example.igor.fish_log.domain.dto._catch.response.CatchResponseDTO;
import com.example.igor.fish_log.domain.entities.Catch;
import com.example.igor.fish_log.exception.custom.NotFoundException;
import com.example.igor.fish_log.mapper.CatchMapper;
import com.example.igor.fish_log.repository.CatchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindCatchByIdUseCase {

    private final CatchRepository catchRepository;

    public CatchResponseDTO execute(Long id) {

        Catch fishCatch = catchRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Catch Not Found"));

        return CatchMapper.toResponseDTO(fishCatch);
    }
}
