package com.example.igor.fish_log.application.controller;

import com.example.igor.fish_log.application.domain.dto.fish_species.response.FishSpecieResponseDTO;
import com.example.igor.fish_log.application.domain.dto.fish_species.response.FishSpecieSummaryDTO;
import com.example.igor.fish_log.application.usecases.fish_species.FindAllFishSpeciesUseCase;
import com.example.igor.fish_log.application.usecases.fish_species.FindFishSpecieByIdUseCase;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(FishSpeciesController.class)
@AutoConfigureMockMvc(addFilters = false)
public class FishSpeciesControllerWebTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FindFishSpecieByIdUseCase findFishSpecieByIdUseCase;

    @MockitoBean
    private FindAllFishSpeciesUseCase findAllFishSpeciesUseCase;

    @Nested
    @DisplayName("api/v1/fish-species")
    class findAll{

        @Test
        @DisplayName("should return paginated fish-species when params are valid")
        void shouldReturnPaginatedFishSpeciesWhenParamsAreValid() throws Exception {
            //arrange
            int page = 0;
            int size = 10;
            FishSpecieSummaryDTO fishSpecieSummaryDTO = new FishSpecieSummaryDTO(1L, "Tucunaré");
            Page<FishSpecieSummaryDTO> expectedPage = new PageImpl<>(
                    List.of(fishSpecieSummaryDTO),
                    PageRequest.of(page, size, Sort.by("id").ascending()),
                    1
            );

            when(findAllFishSpeciesUseCase.execute(page, size)).thenReturn(expectedPage);

            //act
            mockMvc.perform(get("/api/v1/fish-species")
                            .param("page", String.valueOf(page))
                            .param("size", String.valueOf(size))
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.content[0].id").value(1L))
                    .andExpect(jsonPath("$.content[0].commonName").value("Tucunaré"))
                    .andExpect(jsonPath("$.totalElements").value(1));

            //assert
            verify(findAllFishSpeciesUseCase, times(1)).execute(page, size);
        }

        @Test
        @DisplayName("should use default pagination when params are omitted")
        void shouldUseDefaultPaginationWhenParamsAreOmitted() throws Exception {
            //arrange
            FishSpecieSummaryDTO fishSpecieSummaryDTO = new FishSpecieSummaryDTO(1L, "Tucunaré");
            Page<FishSpecieSummaryDTO> expectedPage = new PageImpl<>(
                    List.of(fishSpecieSummaryDTO),
                    PageRequest.of(0, 10, Sort.by("id").ascending()),
                    1
            );

            when(findAllFishSpeciesUseCase.execute(0, 10)).thenReturn(expectedPage);

            //act
            mockMvc.perform(get("/api/v1/fish-species")
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.content[0].id").value(1L))
                    .andExpect(jsonPath("$.content[0].commonName").value("Tucunaré"))
                    .andExpect(jsonPath("$.totalElements").value(1));

            //assert
            verify(findAllFishSpeciesUseCase, times(1)).execute(0, 10);
        }

        @Test
        @DisplayName("should return empty page when no fish-species exist")
        void shouldReturnEmptyPageWhenNoFishSpeciesExist() throws Exception {
            //arrange
            Page<FishSpecieSummaryDTO> expectedPage = new PageImpl<>(
                    List.of(),
                    PageRequest.of(0, 10, Sort.by("id").ascending()),
                    0
            );

            when(findAllFishSpeciesUseCase.execute(0, 10)).thenReturn(expectedPage);

            //act
            mockMvc.perform(get("/api/v1/fish-species")
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.totalElements").value(0));

            //assert
            verify(findAllFishSpeciesUseCase, times(1)).execute(0, 10);
        }

        @Test
        @DisplayName("should return bad request when size is out of bounds")
        void shouldReturnBadRequestWhenSizeIsOutOfBounds() throws Exception {
            //arrange
            int page = 0;
            int size = 31;

            //act
            mockMvc.perform(get("/api/v1/fish-species")
                            .param("page", String.valueOf(page))
                            .param("size", String.valueOf(size))
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest())
                    .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.timeStamp").exists())
                    .andExpect(jsonPath("$.status").value(400))
                    .andExpect(jsonPath("$.error").value("BAD_REQUEST"))
                    .andExpect(jsonPath("$.message").value("Validation error"))
                    .andExpect(jsonPath("$.pathURI").value("/api/v1/fish-species"))
                    .andExpect(jsonPath("$.details").isArray())
                    .andExpect(jsonPath("$.details[0].field").value("size"))
                    .andExpect(jsonPath("$.details[0].message").value("must be less than or equal to 30"));


            //assert
            verifyNoInteractions(findAllFishSpeciesUseCase);
        }

        @Test
        @DisplayName("should return bad request when Page is out of bounds")
        void shouldReturnBadRequestWhenPageIsOutOfBounds() throws Exception {
            //arrange
            int page = -1;
            int size = 25;

            //act
            mockMvc.perform(get("/api/v1/fish-species")
                            .param("page", String.valueOf(page))
                            .param("size", String.valueOf(size))
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest())
                    .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.timeStamp").exists())
                    .andExpect(jsonPath("$.status").value(400))
                    .andExpect(jsonPath("$.error").value("BAD_REQUEST"))
                    .andExpect(jsonPath("$.message").value("Validation error"))
                    .andExpect(jsonPath("$.pathURI").value("/api/v1/fish-species"))
                    .andExpect(jsonPath("$.details").isArray())
                    .andExpect(jsonPath("$.details[0].field").value("page"))
                    .andExpect(jsonPath("$.details[0].message").value("must be greater than or equal to 0"));


            //assert
            verifyNoInteractions(findAllFishSpeciesUseCase);
        }

        @Test
        @DisplayName("should return bad request when param type is invalid")
        void shouldReturnBadRequestWhenParamTypeIsInvalid() throws Exception {
            //act
            mockMvc.perform(get("/api/v1/fish-species")
                            .param("page", "abc")
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest())
                    .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.timeStamp").exists())
                    .andExpect(jsonPath("$.status").value(400))
                    .andExpect(jsonPath("$.error").value("BAD_REQUEST"))
                    .andExpect(jsonPath("$.message").value("Invalid parameter type"))
                    .andExpect(jsonPath("$.pathURI").value("/api/v1/fish-species"))
                    .andExpect(jsonPath("$.details").isArray())
                    .andExpect(jsonPath("$.details[0].field").value("page"))
                    .andExpect(jsonPath("$.details[0].message").value("Invalid value 'abc'. Expected type: int"));

            //assert
            verifyNoInteractions(findAllFishSpeciesUseCase);
        }
    }

    @Nested
    @DisplayName("api/v1/fish-species/{fishId}")
    class findById{

        @Test
        @DisplayName("should return FishSpecie when id exists")
        void shouldReturnFishSpecieWhenIdExists() throws Exception {
            //arrange
            Long fishSpecieId = 10L;
            FishSpecieResponseDTO fishSpecieResponseDTO = new FishSpecieResponseDTO(
                    10L,
                    "Tucunaré",
                    "Cichla ocellaris",
                    "A predatory freshwater"
            );

            when(findFishSpecieByIdUseCase.execute(fishSpecieId)).thenReturn(fishSpecieResponseDTO);

            //act
            mockMvc.perform(get("/api/v1/fish-species/{fishId}", fishSpecieId)
                    .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.id").value(10L))
                    .andExpect(jsonPath("$.commonName").value("Tucunaré"))
                    .andExpect(jsonPath("$.scientificName").value("Cichla ocellaris"))
                    .andExpect(jsonPath("$.description").value("A predatory freshwater"));

            //assert
            verify(findFishSpecieByIdUseCase, times(1)).execute(fishSpecieId);

        }

        @Test
        @DisplayName("should return not found when fish-species does not exist")
        void shouldReturnNotFoundWhenFishSpeciesDoesNotExist() throws Exception {
            //arrange
            Long fishSpecieId = 10L;
            String message = "Fish species not found";

            when(findFishSpecieByIdUseCase.execute(fishSpecieId)).thenThrow(new NotFoundException(message));

            //act
            mockMvc.perform(get("/api/v1/fish-species/{fishId}", fishSpecieId)
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isNotFound())
                    .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.timeStamp").exists())
                    .andExpect(jsonPath("$.status").value(404))
                    .andExpect(jsonPath("$.error").value("NOT_FOUND"))
                    .andExpect(jsonPath("$.message").value(message))
                    .andExpect(jsonPath("$.pathURI").value("/api/v1/fish-species/10"))
                    .andExpect(jsonPath("$.details").isArray());

            //assert
            verify(findFishSpecieByIdUseCase, times(1)).execute(fishSpecieId);
        }

        @Test
        @DisplayName("should return bad request when id format is invalid")
        void shouldReturnBadRequestWhenIdFormatIsInvalid() throws Exception {
            // Arrange
            String invalidId = "abc";

            // Act & Assert
            mockMvc.perform(get("/api/v1/fish-species/{fishId}", invalidId)
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest())
                    .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.timeStamp").exists())
                    .andExpect(jsonPath("$.status").value(400))
                    .andExpect(jsonPath("$.error").value("BAD_REQUEST"))
                    .andExpect(jsonPath("$.message").value("Invalid parameter type"))
                    .andExpect(jsonPath("$.pathURI").value("/api/v1/fish-species/" + invalidId))
                    .andExpect(jsonPath("$.details").isArray())
                    .andExpect(jsonPath("$.details.length()").value(1))
                    .andExpect(jsonPath("$.details[0].field").value("fishId"))
                    .andExpect(jsonPath("$.details[0].message").value("Invalid value 'abc'. Expected type: Long"));

            verifyNoInteractions(findFishSpecieByIdUseCase);
        }
    }
}
