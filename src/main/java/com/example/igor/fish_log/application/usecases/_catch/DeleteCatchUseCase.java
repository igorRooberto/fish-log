package com.example.igor.fish_log.application.usecases._catch;

import com.example.igor.fish_log.application.domain.entities.Catch;
import com.example.igor.fish_log.application.repository.CatchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DeleteCatchUseCase {

    private final CatchRepository catchRepository;

    public void execute(Long id) {

        Optional<Catch> fishCatch = catchRepository.findById(id);

        if(fishCatch.isEmpty()){
            return;
        }

        catchRepository.deleteById(id);
    }
}
