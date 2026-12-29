package cat.itacademy.s04.t02.n01.fruit.service;

import cat.itacademy.s04.t02.n01.fruit.dto.FruitRequestDto;
import cat.itacademy.s04.t02.n01.fruit.dto.FruitResponseDto;
import cat.itacademy.s04.t02.n01.fruit.model.Fruit;
import cat.itacademy.s04.t02.n01.fruit.repository.FruitRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class FruitServiceTest {
    @Mock
    private FruitRepository fruitRepository;

    @InjectMocks
    private FruitService fruitService;

    @Captor
    private ArgumentCaptor<Fruit> fruitCaptor;

    @Test
    void createFruit_givenValidData_returnsSavedFruit() {
        Fruit newFruit = Fruit.of("Banana", 5);
        given(fruitRepository.save(any(Fruit.class)))
                .willReturn(newFruit);

        FruitRequestDto fruitRequestDto = new FruitRequestDto("Banana", 5);
        FruitResponseDto fruitResponseDto = fruitService.createFruit(fruitRequestDto);

        verify(fruitRepository).save(fruitCaptor.capture());
        Fruit capturedFruit = fruitCaptor.getValue();

        assertEquals("Banana", capturedFruit.getName());
        assertEquals(5, capturedFruit.getWeightInKilos());
        assertEquals("Banana", fruitResponseDto.name());
        assertEquals(5, fruitResponseDto.weightInKilos());
    }
}
