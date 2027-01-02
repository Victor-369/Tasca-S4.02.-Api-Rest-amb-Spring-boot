package cat.itacademy.s04.t02.n01.fruit.controller;

import cat.itacademy.s04.t02.n01.fruit.dto.FruitRequestDto;
import cat.itacademy.s04.t02.n01.fruit.dto.FruitResponseDto;
import cat.itacademy.s04.t02.n01.fruit.service.FruitService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/fruits")
public class FruitController {
    private final FruitService fruitService;

    public FruitController(FruitService fruitService) {
        this.fruitService = fruitService;
    }

    @PostMapping
    public ResponseEntity<FruitResponseDto> createFruit(@RequestBody @Valid FruitRequestDto fruitRequestDto) {
        FruitResponseDto fruit = this.fruitService.createFruit(fruitRequestDto);

        return ResponseEntity.created(URI.create("/fruits/" + fruit.id())).body(fruit);
    }

    @GetMapping
    public List<FruitResponseDto> getAllFruits() {
        return this.fruitService.getAllFruits();
    }

    @GetMapping("/{id}")
    public FruitResponseDto getFruitById(@PathVariable Long id) {
        return this.fruitService.getFruitById(id);
    }

    @PutMapping("/{id}")
    public FruitResponseDto updateFruit(@PathVariable Long id, @RequestBody @Valid FruitRequestDto fruitRequestDto) {
        return this.fruitService.updateFruit(id, fruitRequestDto);
    }
}
