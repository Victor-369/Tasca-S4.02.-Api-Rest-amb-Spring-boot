package cat.itacademy.s04.t02.n01.fruit.controller;

import cat.itacademy.s04.t02.n01.fruit.dto.FruitRequestDto;
import cat.itacademy.s04.t02.n01.fruit.dto.FruitResponseDto;
import cat.itacademy.s04.t02.n01.fruit.service.FruitService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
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
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Kiwi"))
                .andExpect(jsonPath("$.weightInKilos").value(10));
    }
}
