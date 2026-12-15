package com.example.igor.fish_log.application.usecases._catch;

import com.example.igor.fish_log.application.domain.entities.Catch;
import com.example.igor.fish_log.application.repository.CatchRepository;
import com.example.igor.fish_log.shared.exception.custom.ForbiddenException;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteCatchUseCase {

    private final CatchRepository catchRepository;

    public void execute(Long userId,Long tripId,Long catchId) {

        Catch catchSaved = catchRepository.findByIdAndFishingTripId(catchId, tripId)
                .orElseThrow(() -> new NotFoundException("Catch Not Found in Fishing Trip"));

        if (!catchSaved.getFishingTrip().getUser().getId().equals(userId)) {
            throw new ForbiddenException("You do not have permission to delete this catch");
        }

        catchRepository.delete(catchSaved);
    }
}
