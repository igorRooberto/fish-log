package com.example.igor.fish_log.application.usecases._catch;

import com.example.igor.fish_log.application.domain.dto._catch.response.CatchResponseDTO;
import com.example.igor.fish_log.application.domain.entities.Catch;
import com.example.igor.fish_log.application.mapper.CatchMapper;
import com.example.igor.fish_log.application.repository.CatchRepository;
import com.example.igor.fish_log.shared.exception.custom.ForbiddenException;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindCatchByIdUseCase {

    private final CatchRepository catchRepository;

    public CatchResponseDTO execute(Long userId, Long tripId, Long catchId){
        Catch catchSaved = catchRepository.findByIdAndFishingTripIdWithDetails(catchId, tripId)
                .orElseThrow(() -> new NotFoundException("Catch Not Found in Fishing Trip"));

        if (!catchSaved.getFishingTrip().getUser().getId().equals(userId)) {
            throw new ForbiddenException("You do not have permission to view this catch");
        }

        return CatchMapper.toResponseDTO(catchSaved);
    }

}
