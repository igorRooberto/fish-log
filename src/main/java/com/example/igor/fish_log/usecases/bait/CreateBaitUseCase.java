package com.example.igor.fish_log.usecases.bait;

import com.example.igor.fish_log.domain.dto.bait.request.BaitRequestDTO;
import com.example.igor.fish_log.domain.entities.Bait;
import com.example.igor.fish_log.exception.custom.ConflictException;
import com.example.igor.fish_log.mapper.BaitMapper;
import com.example.igor.fish_log.repository.BaitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateBaitUseCase {

    private final BaitRepository baitRepository;

    public Long execute(BaitRequestDTO requestDTO) {

        if (baitRepository.existsByName(requestDTO.name())) {
            throw new ConflictException("Bait already exists");
        }

        Bait bait = BaitMapper.toEntity(requestDTO);

        Bait baitSaved = baitRepository.save(bait);

        return baitSaved.getId();
    }
}
