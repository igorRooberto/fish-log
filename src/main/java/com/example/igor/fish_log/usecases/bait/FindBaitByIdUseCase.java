package com.example.igor.fish_log.usecases.bait;

import com.example.igor.fish_log.domain.dto.bait.response.BaitResponseDTO;
import com.example.igor.fish_log.domain.entities.Bait;
import com.example.igor.fish_log.exception.custom.NotFoundException;
import com.example.igor.fish_log.mapper.BaitMapper;
import com.example.igor.fish_log.repository.BaitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindBaitByIdUseCase {

    private final BaitRepository baitRepository;

    public BaitResponseDTO execute(Long id) {

        Bait bait = baitRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Bait Not Found"));

        return BaitMapper.toResponseDTO(bait);
    }
}
