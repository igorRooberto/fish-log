package com.example.igor.fish_log.usecases.bait;

import com.example.igor.fish_log.domain.dto.bait.response.BaitResponseDTO;
import com.example.igor.fish_log.mapper.BaitMapper;
import com.example.igor.fish_log.repository.BaitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindAllBaitsUseCase {

    private final BaitRepository baitRepository;

    public Page<BaitResponseDTO> execute(int page, int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").ascending()
        );

        return baitRepository.findAll(pageable)
                .map(BaitMapper::toResponseDTO);
    }
}
