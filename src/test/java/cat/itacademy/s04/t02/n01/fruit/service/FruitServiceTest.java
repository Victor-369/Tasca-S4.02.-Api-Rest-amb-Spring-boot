package cat.itacademy.s04.t02.n01.fruit.service;

import cat.itacademy.s04.t02.n01.fruit.dto.FruitRequestDto;
import cat.itacademy.s04.t02.n01.fruit.dto.FruitResponseDto;
import cat.itacademy.s04.t02.n01.fruit.exception.FruitNotFoundException;
import cat.itacademy.s04.t02.n01.fruit.model.Fruit;
import cat.itacademy.s04.t02.n01.fruit.repository.FruitRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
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
        Fruit savedFruit = Fruit.of("Banana", 5);
        ReflectionTestUtils.setField(savedFruit, "id", 1L);
        given(fruitRepository.save(any(Fruit.class)))
                .willReturn(savedFruit);

        FruitRequestDto fruitRequestDto = new FruitRequestDto("Banana", 5);
        FruitResponseDto fruitResponseDto = fruitService.createFruit(fruitRequestDto);

        verify(fruitRepository).save(fruitCaptor.capture());
        Fruit capturedFruit = fruitCaptor.getValue();

        assertEquals("Banana", capturedFruit.getName());
        assertEquals(5, capturedFruit.getWeightInKilos());
        assertEquals("Banana", fruitResponseDto.name());
        assertEquals(5, fruitResponseDto.weightInKilos());

        assertEquals(1L, fruitResponseDto.id());
    }

    @Test
    void getAllFruits_whenNoFruitsExist_returnsEmptyList() {
        given(fruitRepository.findAll())
                .willReturn(List.of());

        List<FruitResponseDto> listFruits = fruitService.getAllFruits();

        assertTrue(listFruits.isEmpty());
    }

    @Test
    void getAllFruits_whenFruitsExist_returnsAllFruits() {
        Fruit kiwi = Fruit.of("Kiwi", 3);
        ReflectionTestUtils.setField(kiwi, "id", 1L);
        Fruit banana = Fruit.of("Banana", 1);
        ReflectionTestUtils.setField(banana, "id", 2L);
        given(fruitRepository.findAll())
                .willReturn(List.of(kiwi, banana));
        List<FruitResponseDto> expectedFruits = List.of(new FruitResponseDto(1L, "Kiwi", 3),
                new FruitResponseDto(2L, "Banana", 1));

        List<FruitResponseDto> listFruits = fruitService.getAllFruits();

        assertEquals(expectedFruits, listFruits);
    }

    @Test
    void getFruitById_givenExistingId_returnsFruit() {
        Fruit banana = Fruit.of("Banana", 1);
        ReflectionTestUtils.setField(banana, "id", 1L);
        given(fruitRepository.findById(1L))
                .willReturn(Optional.of(banana));
        FruitResponseDto expectedFruit = new FruitResponseDto(1L, "Banana", 1);

        FruitResponseDto fruitResponseDto = fruitService.getFruitById(1L);

        assertEquals(expectedFruit, fruitResponseDto);
    }

    @Test
    void getFruitById_givenUnknownId_throwsFruitNotFoundException() {
        given(fruitRepository.findById(99L))
                .willReturn(Optional.empty());

        FruitNotFoundException exception = assertThrows(
                FruitNotFoundException.class,
                () -> fruitService.getFruitById(99L)
        );

        assertEquals("Fruit with ID 99 not found", exception.getMessage());
    }

    @Test
    void updateFruit_givenExistingId_returnsUpdatedFruit() {
        Fruit kiwi = Fruit.of("Kiwi", 3);
        ReflectionTestUtils.setField(kiwi, "id", 5L);
        given(fruitRepository.findById(5L))
                .willReturn(Optional.of(kiwi));

        FruitRequestDto fruitRequestDto = new FruitRequestDto("Kiwi2", 10);
        FruitResponseDto fruitResponseDto = fruitService.updateFruit(5L, fruitRequestDto);

        assertEquals("Kiwi2", kiwi.getName());
        assertEquals(10, kiwi.getWeightInKilos());
        assertEquals(5L, fruitResponseDto.id());
        assertEquals("Kiwi2", fruitResponseDto.name());
        assertEquals(10, fruitResponseDto.weightInKilos());
    }

    @Test
    void updateFruit_givenUnknownId_throwsFruitNotFoundException() {
        FruitRequestDto fruitRequestDto = new FruitRequestDto("Kiwi3", 7);
        given(fruitRepository.findById(99L))
                .willReturn(Optional.empty());

        FruitNotFoundException exception = assertThrows(
                FruitNotFoundException.class,
                () -> fruitService.updateFruit(99L, fruitRequestDto)
        );

        assertEquals("Fruit with ID 99 not found", exception.getMessage());
    }
}
