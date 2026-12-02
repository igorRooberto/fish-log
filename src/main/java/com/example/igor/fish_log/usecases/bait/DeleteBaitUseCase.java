package com.example.igor.fish_log.usecases.bait;

import com.example.igor.fish_log.domain.entities.Bait;
import com.example.igor.fish_log.repository.BaitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DeleteBaitUseCase {

    private final BaitRepository baitRepository;

    public void execute(Long id) {

        Optional<Bait> bait = baitRepository.findById(id);

        if (bait.isEmpty()) {
            return;
        }

        baitRepository.delete(bait.get());
    }
}
