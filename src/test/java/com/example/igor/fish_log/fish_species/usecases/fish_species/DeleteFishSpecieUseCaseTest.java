package com.example.igor.fish_log.fish_species.usecases.fish_species;

import com.example.igor.fish_log.repository.CatchRepository;
import com.example.igor.fish_log.repository.FishSpeciesRepository;
import com.example.igor.fish_log.usecases.fish_species.DeleteFishSpecieUseCase;
import org.junit.jupiter.api.BeforeEach;
import static org.mockito.Mockito.mock;

public class DeleteFishSpecieUseCaseTest {

    private FishSpeciesRepository fishSpeciesRepository;
    private CatchRepository catchRepository;
    private DeleteFishSpecieUseCase deleteFishSpecieUseCase;

    @BeforeEach
    void setUp(){
        fishSpeciesRepository = mock(FishSpeciesRepository.class);
        catchRepository = mock(CatchRepository.class);
        deleteFishSpecieUseCase = new DeleteFishSpecieUseCase(fishSpeciesRepository, catchRepository);
    }
}
