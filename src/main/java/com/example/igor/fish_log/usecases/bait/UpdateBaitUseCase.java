package com.example.igor.fish_log.usecases.bait;

import com.example.igor.fish_log.domain.dto.bait.request.BaitRequestDTO;
import com.example.igor.fish_log.domain.entities.Bait;
import com.example.igor.fish_log.exception.custom.ConflictException;
import com.example.igor.fish_log.exception.custom.NotFoundException;
import com.example.igor.fish_log.repository.BaitRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateBaitUseCase {

    private final BaitRepository baitRepository;

    @Transactional
    public void execute(Long id, BaitRequestDTO requestDTO) {

        Bait bait = baitRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Bait Not Found"));

        if (baitRepository.existsByNameAndIdNot(requestDTO.name(), id)) {
            throw new ConflictException("Bait already exists");
        }

        bait.updateBait(
                requestDTO.name(),
                requestDTO.type(),
                requestDTO.description()
        );
    }
}
