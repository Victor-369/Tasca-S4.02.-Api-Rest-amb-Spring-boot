package cat.itacademy.s04.t02.n01.fruit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;
import org.springframework.transaction.annotation.Transactional;
import org.junit.jupiter.api.Test;

import cat.itacademy.s04.t02.n01.fruit.model.Fruit;
import cat.itacademy.s04.t02.n01.fruit.repository.FruitRepository;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Transactional
@SpringBootTest
@AutoConfigureMockMvc
public class FruitApiIntegrationTest {
    @Autowired
    MockMvcTester mvc;

    @Autowired
    FruitRepository fruitRepository;

    @Test
    void createFruit_givenValidData_persistsFruit() {
        MvcTestResult mvcTestResult = mvc.post().uri("/fruits")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "name": "Kiwi",
                        "weightInKilos": 10
                    }
                    """).exchange();

        assertThat(mvcTestResult).hasStatus(HttpStatus.CREATED);
        assertThat(mvcTestResult).bodyJson().extractingPath("$.id").isNotNull();
        assertThat(mvcTestResult).bodyJson().extractingPath("$.name").isEqualTo("Kiwi");
        assertThat(mvcTestResult).bodyJson().extractingPath("$.weightInKilos").isEqualTo(10);

        List<Fruit> listFruits = fruitRepository.findAll();
        assertThat(listFruits).hasSize(1);
        assertThat(listFruits.getFirst().getName()).isEqualTo("Kiwi");
        assertThat(listFruits.getFirst().getWeightInKilos()).isEqualTo(10);
    }
}
