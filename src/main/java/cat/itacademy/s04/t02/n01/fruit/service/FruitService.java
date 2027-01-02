package cat.itacademy.s04.t02.n01.fruit.service;

import cat.itacademy.s04.t02.n01.fruit.dto.FruitRequestDto;
import cat.itacademy.s04.t02.n01.fruit.dto.FruitResponseDto;
import cat.itacademy.s04.t02.n01.fruit.exception.FruitNotFoundException;
import cat.itacademy.s04.t02.n01.fruit.model.Fruit;
import cat.itacademy.s04.t02.n01.fruit.repository.FruitRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FruitService {
    private final FruitRepository fruitRepository;

    public FruitService(FruitRepository fruitRepository) {
        this.fruitRepository = fruitRepository;
    }

    @Transactional
    public FruitResponseDto createFruit(FruitRequestDto fruitRequestDto) {
        Fruit newFruit = Fruit.of(fruitRequestDto.name(), fruitRequestDto.weightInKilos());

        Fruit savedFruit = this.fruitRepository.save(newFruit);

        return FruitResponseDto.from(savedFruit);
    }

    @Transactional(readOnly = true)
    public List<FruitResponseDto> getAllFruits() {
        return fruitRepository.findAll()
                .stream()
                .map(FruitResponseDto::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public FruitResponseDto getFruitById(Long id) {
        return this.fruitRepository.findById(id)
                .map(FruitResponseDto::from)
                .orElseThrow(() -> new FruitNotFoundException(id));
    }

    @Transactional
    public FruitResponseDto updateFruit(Long id, FruitRequestDto fruitRequestDto) {
        Fruit fruit = this.fruitRepository.findById(id)
                .orElseThrow(() -> new FruitNotFoundException(id));

        fruit.update(fruitRequestDto.name(), fruitRequestDto.weightInKilos());

        return FruitResponseDto.from(fruit);
    }
}
