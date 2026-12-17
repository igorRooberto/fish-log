package com.example.igor.fish_log.application.controller;

import com.example.igor.fish_log.application.domain.dto.bait.response.BaitResponseDTO;
import com.example.igor.fish_log.application.domain.dto.bait.response.BaitSummaryDTO;
import com.example.igor.fish_log.application.usecases.bait.FindAllBaitsUseCase;
import com.example.igor.fish_log.application.usecases.bait.FindBaitByIdUseCase;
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
import tools.jackson.databind.ObjectMapper;
import java.util.List;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BaitController.class)
@AutoConfigureMockMvc(addFilters = false)
class BaitControllerWebTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private FindAllBaitsUseCase findAllBaitsUseCase;

    @MockitoBean
    private FindBaitByIdUseCase findBaitByIdUseCase;

    @Nested
    @DisplayName("/api/v1/baits")
    class findAll{

        @Test
        @DisplayName("should return paginated baits when params are valid")
        void shouldReturnPaginatedBaitsWhenParamsAreValid() throws Exception {
            //arrange
            int page = 0;
            int size = 10;
            BaitSummaryDTO summary = new BaitSummaryDTO(1L, "Spinnerbait");
            Page<BaitSummaryDTO> expectedPage = new PageImpl<>(
                    List.of(summary),
                    PageRequest.of(page, size, Sort.by("id").ascending()),
                    1
            );

            when(findAllBaitsUseCase.execute(page, size)).thenReturn(expectedPage);

            //act
            mockMvc.perform(get("/api/v1/baits")
                            .param("page", String.valueOf(page))
                            .param("size", String.valueOf(size))
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.content[0].id").value(1L))
                    .andExpect(jsonPath("$.content[0].name").value("Spinnerbait"))
                    .andExpect(jsonPath("$.totalElements").value(1));


            //assert
            verify(findAllBaitsUseCase, times(1)).execute(page, size);
        }

        @Test
        @DisplayName("should use default pagination when params are omitted")
        void shouldUseDefaultPaginationWhenParamsAreOmitted() throws Exception {
            //arrange
            BaitSummaryDTO summary = new BaitSummaryDTO(1L, "Spinnerbait");
            Page<BaitSummaryDTO> expectedPage = new PageImpl<>(
                    List.of(summary),
                    PageRequest.of(0, 10, Sort.by("id").ascending()),
                    1
            );

            when(findAllBaitsUseCase.execute(0, 10)).thenReturn(expectedPage);

            //act
            mockMvc.perform(get("/api/v1/baits")
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.content[0].id").value(1L))
                    .andExpect(jsonPath("$.content[0].name").value("Spinnerbait"))
                    .andExpect(jsonPath("$.totalElements").value(1));


            //assert
            verify(findAllBaitsUseCase, times(1)).execute(0, 10);

        }

        @Test
        @DisplayName("should return empty page when no baits exist")
        void shouldReturnEmptyPageWhenNoBaitsExist() throws Exception {
            //arrange
            Page<BaitSummaryDTO> expectedPage = new PageImpl<>(
                    List.of(),
                    PageRequest.of(0, 10, Sort.by("id").ascending()),
                    0
            );

            when(findAllBaitsUseCase.execute(0, 10)).thenReturn(expectedPage);

            //act
            mockMvc.perform(get("/api/v1/baits")
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.totalElements").value(0));

            //assert
            verify(findAllBaitsUseCase, times(1)).execute(0, 10);
        }

        @Test
        @DisplayName("should return bad request when page or size is out of bounds")
        void shouldReturnBadRequestWhenPageOrSizeIsOutOfBounds() throws Exception {
            //act
            mockMvc.perform(get("/api/v1/baits")
                            .param("page", "0")
                            .param("size", "31")
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest())
                    .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.timeStamp").exists())
                    .andExpect(jsonPath("$.status").value(400))
                    .andExpect(jsonPath("$.error").value("BAD_REQUEST"))
                    .andExpect(jsonPath("$.message").value("Validation error"))
                    .andExpect(jsonPath("$.pathURI").value("/api/v1/baits"))
                    .andExpect(jsonPath("$.details").isArray())
                    .andExpect(jsonPath("$.details[0].field").value("size"))
                    .andExpect(jsonPath("$.details[0].message").value("must be less than or equal to 30"));


            //assert
            verifyNoInteractions(findAllBaitsUseCase);
        }

        @Test
        @DisplayName("should return bad request when param type is invalid")
        void shouldReturnBadRequestWhenParamTypeIsInvalid() throws Exception {
            mockMvc.perform(get("/api/v1/baits")
                            .param("page", "abc")
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest())
                    .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.timeStamp").exists())
                    .andExpect(jsonPath("$.status").value(400))
                    .andExpect(jsonPath("$.error").value("BAD_REQUEST"))
                    .andExpect(jsonPath("$.message").value("Invalid parameter type"))
                    .andExpect(jsonPath("$.pathURI").value("/api/v1/baits"))
                    .andExpect(jsonPath("$.details").isArray())
                    .andExpect(jsonPath("$.details[0].field").value("page"))
                    .andExpect(jsonPath("$.details[0].message").value("Invalid value 'abc'. Expected type: int"));

            //assert
            verifyNoInteractions(findAllBaitsUseCase);
        }
    }

    @Nested
    @DisplayName("/api/v1/baits/{baitId}")
    class findById{

        @Test
        @DisplayName("should return bait when id exists")
        void shouldReturnBaitWhenIdExists() throws Exception {
            //arrange
            Long baitId = 1L;
            BaitResponseDTO responseDTO = new BaitResponseDTO(
                    baitId,
                    "Spinnerbait",
                    "Artificial",
                    "Metal blade lure for predatory fish"
            );

            when(findBaitByIdUseCase.execute(baitId)).thenReturn(responseDTO);

            //act
                mockMvc.perform(get("/api/v1/baits/{baitId}", baitId)
                                .accept(MediaType.APPLICATION_JSON))
                        .andExpect(status().isOk())
                        .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                        .andExpect(jsonPath("$.id").value(1L))
                        .andExpect(jsonPath("$.name").value("Spinnerbait"))
                        .andExpect(jsonPath("$.type").value("Artificial"))
                        .andExpect(jsonPath("$.description").value("Metal blade lure for predatory fish"));

            //assert
            verify(findBaitByIdUseCase, times(1)).execute(baitId);
        }

        @Test
        @DisplayName("should return not found when bait does not exist")
        void shouldReturnNotFoundWhenBaitDoesNotExist() throws Exception {
            //arrange
            Long baitId = 1L;
            String message = "Bait Not Found";

            when(findBaitByIdUseCase.execute(baitId)).thenThrow(new NotFoundException(message));

            //act
            mockMvc.perform(get("/api/v1/baits/{baitId}", baitId)
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isNotFound())
                    .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.timeStamp").exists())
                    .andExpect(jsonPath("$.status").value(404))
                    .andExpect(jsonPath("$.error").value("NOT_FOUND"))
                    .andExpect(jsonPath("$.message").value(message))
                    .andExpect(jsonPath("$.message").value(message))
                    .andExpect(jsonPath("$.pathURI").value("/api/v1/baits/1"))
                    .andExpect(jsonPath("$.details").isArray());

            //assert
            verify(findBaitByIdUseCase, times(1)).execute(baitId);
        }

        @Test
        @DisplayName("should return bad request when id format is invalid")
        void shouldReturnBadRequestWhenIdFormatIsInvalid() throws Exception {
            // Arrange
            String invalidId = "abc";

            // Act & Assert
            mockMvc.perform(get("/api/v1/baits/{baitId}", invalidId)
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest())
                    .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.timeStamp").exists())
                    .andExpect(jsonPath("$.status").value(400))
                    .andExpect(jsonPath("$.error").value("BAD_REQUEST"))
                    .andExpect(jsonPath("$.message").value("Invalid parameter type"))
                    .andExpect(jsonPath("$.pathURI").value("/api/v1/baits/" + invalidId))
                    .andExpect(jsonPath("$.details").isArray())
                    .andExpect(jsonPath("$.details.length()").value(1))
                    .andExpect(jsonPath("$.details[0].field").value("baitId"))
                    .andExpect(jsonPath("$.details[0].message")
                            .value("Invalid value 'abc'. Expected type: Long"));

            verifyNoInteractions(findBaitByIdUseCase);
        }
    }
}