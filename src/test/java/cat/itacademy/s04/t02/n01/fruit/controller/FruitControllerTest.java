package cat.itacademy.s04.t02.n01.fruit.controller;

import cat.itacademy.s04.t02.n01.fruit.dto.FruitRequestDto;
import cat.itacademy.s04.t02.n01.fruit.dto.FruitResponseDto;
import cat.itacademy.s04.t02.n01.fruit.exception.FruitNotFoundException;
import cat.itacademy.s04.t02.n01.fruit.service.FruitService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FruitController.class)
public class FruitControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FruitService fruitService;

    @Test
    void createFruit_givenValidData_returnsCreatedFruit() throws Exception {
        given(fruitService.createFruit(new FruitRequestDto("Kiwi", 10)))
                .willReturn(new FruitResponseDto(1L, "Kiwi", 10));

        mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Kiwi",
                                    "weightInKilos": 10
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string(HttpHeaders.LOCATION, "/fruits/1"))
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Kiwi"))
                .andExpect(jsonPath("$.weightInKilos").value(10));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createFruit_whenNameIsBlank_returnsBadRequest(String name) throws Exception {
        mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "%s",
                                    "weightInKilos": 10
                                }
                                """.formatted(name)))
                .andExpect(status().isBadRequest());
    }

    @ParameterizedTest
    @ValueSource(ints = {-9, 0})
    void createFruit_whenWeightIsNotPositive_returnsBadRequest(int weight) throws Exception {
        mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Banana",
                                    "weightInKilos": %d
                                }
                                """.formatted(weight)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createFruit_whenNameIsTooLong_returnsBadRequest() throws Exception {
        String name = "A".repeat(256);

        mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "%s",
                                    "weightInKilos": 10
                                }
                                """.formatted(name)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createFruit_whenNameHasMaximumLength_returnsCreated() throws Exception {
        String name = "A".repeat(255);
        given(fruitService.createFruit(new FruitRequestDto(name, 10)))
                .willReturn(new FruitResponseDto(1L, name, 10));

        mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "%s",
                                    "weightInKilos": 10
                                }
                                """.formatted(name)))
                .andExpect(status().isCreated());
    }

    @Test
    void createFruit_whenWeightIsDecimal_returnsBadRequest() throws Exception {
        mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Kiwi",
                                    "weightInKilos": 10.7
                                }
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getAllFruits_whenFruitsExist_returnsAllFruits() throws Exception {
        given(fruitService.getAllFruits())
                .willReturn(List.of(new FruitResponseDto(1L, "Kiwi", 2),
                        new FruitResponseDto(2L, "Banana", 1)));

        mockMvc.perform(get("/fruits"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].name").value("Kiwi"))
                .andExpect(jsonPath("$[0].weightInKilos").value(2))
                .andExpect(jsonPath("$[1].id").value(2L))
                .andExpect(jsonPath("$[1].name").value("Banana"))
                .andExpect(jsonPath("$[1].weightInKilos").value(1));
    }

    @Test
    void getAllFruits_whenNoFruitsExist_returnsEmptyArray() throws Exception {
        given(fruitService.getAllFruits())
                .willReturn(List.of());

        mockMvc.perform(get("/fruits"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$").isEmpty());
    }

    @Test
    void getFruitById_givenExistingId_returnsFruit() throws Exception {
        given(fruitService.getFruitById(9L))
                .willReturn(new FruitResponseDto(9L, "Kiwi", 2));

        mockMvc.perform(get("/fruits/9"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(9L))
                .andExpect(jsonPath("$.name").value("Kiwi"))
                .andExpect(jsonPath("$.weightInKilos").value(2));
    }

    @Test
    void getFruitById_givenUnknownId_returnsNotFound() throws Exception {
        given(fruitService.getFruitById(99L))
                .willThrow(new FruitNotFoundException(99L));

        mockMvc.perform(get("/fruits/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.detail").value("Fruit with ID 99 not found"));
    }

    @Test
    void getFruitById_whenIdIsNotNumeric_returnsBadRequest() throws Exception {
        mockMvc.perform(get("/fruits/abc"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateFruit_givenValidData_returnsUpdatedFruit() throws Exception {
        FruitRequestDto fruitRequestDto = new FruitRequestDto("Kiwi3", 7);
        given(fruitService.updateFruit(99L, fruitRequestDto))
                .willReturn(new FruitResponseDto(99L, "Kiwi3", 7));

        mockMvc.perform(put("/fruits/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Kiwi3",
                                    "weightInKilos": 7
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(99L))
                .andExpect(jsonPath("$.name").value("Kiwi3"))
                .andExpect(jsonPath("$.weightInKilos").value(7));
    }
}
