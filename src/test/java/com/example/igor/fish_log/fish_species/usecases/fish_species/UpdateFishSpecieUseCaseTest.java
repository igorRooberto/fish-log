package com.example.igor.fish_log.fish_species.usecases.fish_species;

import com.example.igor.fish_log.repository.FishSpeciesRepository;
import com.example.igor.fish_log.usecases.fish_species.UpdateFishSpecieUseCase;
import org.junit.jupiter.api.BeforeEach;
import static org.mockito.Mockito.mock;

public class UpdateFishSpecieUseCaseTest {

    private FishSpeciesRepository fishSpeciesRepository;
    private UpdateFishSpecieUseCase updateFishSpecieUseCase;

    @BeforeEach
    void setUp(){
        fishSpeciesRepository = mock(FishSpeciesRepository.class);
        updateFishSpecieUseCase = new UpdateFishSpecieUseCase(fishSpeciesRepository);
    }
}
