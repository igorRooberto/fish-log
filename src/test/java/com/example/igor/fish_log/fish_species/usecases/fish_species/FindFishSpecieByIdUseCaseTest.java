package com.example.igor.fish_log.fish_species.usecases.fish_species;

import com.example.igor.fish_log.repository.FishSpeciesRepository;
import com.example.igor.fish_log.usecases.fish_species.FindFishSpecieByIdUseCase;
import org.junit.jupiter.api.BeforeEach;
import static org.mockito.Mockito.mock;

public class FindFishSpecieByIdUseCaseTest {

    private FishSpeciesRepository fishSpeciesRepository;
    private FindFishSpecieByIdUseCase findFishSpecieByIdUseCase;

    @BeforeEach
    void setUp(){
        fishSpeciesRepository = mock(FishSpeciesRepository.class);
        findFishSpecieByIdUseCase = new FindFishSpecieByIdUseCase(fishSpeciesRepository);
    }
}
