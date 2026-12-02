package com.example.igor.fish_log.usecases._catch;

import com.example.igor.fish_log.domain.dto._catch.response.CatchResponseDTO;
import com.example.igor.fish_log.mapper.CatchMapper;
import com.example.igor.fish_log.repository.CatchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindAllCatchesUseCase {

    private final CatchRepository catchRepository;

    public Page<CatchResponseDTO> execute(int page, int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").ascending()
        );

        return catchRepository.findAll(pageable)
                .map(CatchMapper::toResponseDTO);
    }
}
