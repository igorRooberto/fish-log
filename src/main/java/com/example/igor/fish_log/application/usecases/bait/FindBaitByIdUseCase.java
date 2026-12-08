package com.example.igor.fish_log.application.usecases.bait;

import com.example.igor.fish_log.application.domain.dto.bait.response.BaitResponseDTO;
import com.example.igor.fish_log.application.domain.entities.Bait;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import com.example.igor.fish_log.application.mapper.BaitMapper;
import com.example.igor.fish_log.application.repository.BaitRepository;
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
