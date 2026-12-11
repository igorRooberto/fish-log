package com.example.igor.fish_log.application.usecases._catch;

import com.example.igor.fish_log.application.domain.entities.Catch;
import com.example.igor.fish_log.application.repository.CatchRepository;
import com.example.igor.fish_log.shared.exception.custom.ForbiddenException;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DeleteCatchUseCase {

    private final CatchRepository catchRepository;

    public void execute(Long userId,Long id) {

        if (!catchRepository.existsById(id)) {
            throw new NotFoundException("Catch Not Found");
        }

        if(!catchRepository.existsByIdAndFishingTripUserId(id, userId)){
            throw new ForbiddenException("You do not have permission to delete this catch");
        }

        catchRepository.deleteById(id);
    }
}
