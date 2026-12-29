package cat.itacademy.s04.t02.n01.fruit.service;

import cat.itacademy.s04.t02.n01.fruit.dto.FruitRequestDto;
import cat.itacademy.s04.t02.n01.fruit.dto.FruitResponseDto;
import cat.itacademy.s04.t02.n01.fruit.model.Fruit;
import cat.itacademy.s04.t02.n01.fruit.repository.FruitRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FruitService {
    private final FruitRepository fruitRepository;
    public FruitService(FruitRepository fruitRepository) {
        this.fruitRepository = fruitRepository;
    }

    @Transactional
    public FruitResponseDto createFruit(FruitRequestDto fruitRequestDto)  {
        Fruit newFruit = Fruit.of(fruitRequestDto.name(), fruitRequestDto.weightInKilos());

        Fruit savedFruit = this.fruitRepository.save(newFruit);

        return new FruitResponseDto(savedFruit.getId(), savedFruit.getName(),
                savedFruit.getWeightInKilos());
    }
}
